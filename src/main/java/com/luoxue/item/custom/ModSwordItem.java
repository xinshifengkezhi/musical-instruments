package com.luoxue.item.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ModSwordItem extends SwordItem {

    public ModSwordItem(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient){
            ServerWorld serverWorld = (ServerWorld) world;
            // 计算方向向量 u（从玩家指向实体）
            Vec3d startPos = user.getEyePos();
            Vec3d lookVec = user.getRotationVec(1.0f);

            this.spawnParticlesWithSche(serverWorld, startPos, lookVec);

            //扣除一点耐久
            stack.damage(1, user, (p) -> p.sendToolBreakStatus(hand));
        }
        return TypedActionResult.success(stack);
    }

    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        stack.damage(1, attacker, (e) -> {
            e.sendEquipmentBreakStatus(EquipmentSlot.MAINHAND);
        });
        ServerWorld serverWorld = (ServerWorld) target.getWorld();
        if (!target.getWorld().isClient){
            // 计算方向向量 u（从玩家指向实体）
            Vec3d targetPos = target.getPos().add(0, target.getHeight() / 2, 0);
            Vec3d playerPos = attacker.getPos().add(0, attacker.getHeight() / 2, 0);
            Vec3d u = targetPos.subtract(playerPos).normalize();
            this.spawnParticlesWithSche(serverWorld, targetPos, u);
        }
        return true;
    }

    private void spawnParticlesWithSche(ServerWorld serverWorld, Vec3d entityCenter, Vec3d u) {

        // 构建正交基 {u, w, t}，w 与 u 不共线
        Vec3d w;
        if (Math.abs(u.x) < 0.99999) {
            w = new Vec3d(0, -u.z, u.y);
        } else {
            w = new Vec3d(u.z, 0, -u.x);
        }
        w = w.normalize();
        Vec3d t = u.crossProduct(w).normalize();

        // 随机选取半圆面的朝向（法向）
        double randomAngle = Math.random() * 2 * Math.PI;
        Vec3d v = w.multiply(Math.cos(randomAngle)).add(t.multiply(Math.sin(randomAngle)));

        final int particleCount = 40;
        final double radius = 2.0;
        final double moveSpeed = 0.1;          // 每 tick 移动距离
        final int duration = 200;               // 总 tick 数（移动步数）

        // 预计算半圆上每个粒子相对于圆心的偏移量（固定不变）
        Vec3d[] offsets = new Vec3d[particleCount];
        for (int i = 0; i < particleCount; i++) {
            double angle = (Math.PI / particleCount) * i - Math.PI / 2;
            double cosPhi = Math.cos(angle);
            double sinPhi = Math.sin(angle);
            offsets[i] = u.multiply(radius * cosPhi).add(v.multiply(radius * sinPhi));
        }

        // 调度线程池，仅用于定时提交主线程任务
        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        // 状态变量（需用数组以实现“effectively final”）
        final Vec3d[] currentCenter = { entityCenter };
        final int[] ticks = { 0 };

        // 提交第一个任务（立即执行）
        scheduler.submit(() -> {
            serverWorld.getServer().execute(() -> {
                // 生成第一组粒子
                generateParticles(serverWorld, currentCenter[0], offsets);
            });
        });

        // 之后每隔 1 tick (50ms) 生成一组，共 duration-1 次
        for (int i = 1; i < duration; i++) {
            scheduler.schedule(() -> {
                serverWorld.getServer().execute(() -> {
                    if (serverWorld.getServer().isStopping()) return;

                    // 移动中心
                    currentCenter[0] = currentCenter[0].add(u.multiply(moveSpeed));
                    ticks[0]++;

                    // 生成该 tick 的一组粒子
                    generateParticles(serverWorld, currentCenter[0], offsets);
                });
            }, i * 50L, TimeUnit.MILLISECONDS); // 50ms = 1 游戏刻
        }

        // 所有任务完成后关闭线程池（避免内存泄漏）
        scheduler.schedule(scheduler::shutdown, duration * 50L + 100, TimeUnit.MILLISECONDS);
    }

    // 辅助方法：在指定中心生成一组半圆粒子
    private void generateParticles(ServerWorld world, Vec3d center, Vec3d[] offsets) {
        for (Vec3d offset : offsets) {
            Vec3d pos = center.add(offset);
            world.spawnParticles(
                    ParticleTypes.END_ROD,
                    pos.x, pos.y, pos.z,
                    1,         // 数量
                    0, 0, 0,   // 速度（不移动，自然消散）
                    0          // 额外速度因子
            );
            BlockPos particleBlockPos = new BlockPos((int) pos.x, (int) pos.y, (int) pos.z);
            BlockState blockState = world.getBlockState(particleBlockPos);

            if (!blockState.isAir()){
                //判断流体逻辑
                FluidState fluidState = blockState.getFluidState();
                if (!fluidState.isEmpty()){
                    world.setBlockState(particleBlockPos, Blocks.AIR.getDefaultState(), 3);
                    world.spawnParticles(ParticleTypes.SPLASH,
                            particleBlockPos.getX() + 0.5,
                            particleBlockPos.getY() + 0.5,
                            particleBlockPos.getZ() + 0.5,
                            5,
                            0.2, 0.2, 0.2,
                            0.1);
                }else if (blockState.getHardness(world, particleBlockPos) == 0.0F){
                    world.breakBlock(particleBlockPos, true);
                }
            }

        }
        Box area = new Box(center.x - 1.5, center.y - 1.5, center.z - 1.5,
                center.x + 1.5, center.y + 1.5, center.z + 1.5);
        List<LivingEntity> entities = world.getEntitiesByClass(LivingEntity.class, area, entity -> true);
        DamageSources damageSources = world.getDamageSources();
        for (LivingEntity entity : entities) {
            if (entity.squaredDistanceTo(center) <= 4.0) {
                entity.damage(damageSources.magic(), 2.0f);
            }
        }
    }
}
