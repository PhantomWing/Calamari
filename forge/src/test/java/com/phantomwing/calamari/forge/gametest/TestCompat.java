package com.phantomwing.calamari.forge.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * Each call a test body makes whose shape differs between Minecraft versions, behind one signature, so the
 * bodies read the same on every line. This class is the line's own.
 */
public final class TestCompat {
    private TestCompat() {
    }

    /** Fails the test. {@code GameTestHelper.fail} takes a Component from 1.21.5. */
    public static void fail(GameTestHelper helper, String message) {
        helper.fail(message);
    }

    /**
     * One cast's catch, rolled as a fishing hook rolls it: the root fishing table, a fishing rod as the
     * tool, from where the test stands. Loot tables are the server's loot data until 1.20.5 made them a
     * registry.
     */
    public static List<ItemStack> fish(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        LootTable table = level.getServer().getLootData().getLootTable(BuiltInLootTables.FISHING);
        LootParams params = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(helper.absolutePos(BlockPos.ZERO)))
                .withParameter(LootContextParams.TOOL, new ItemStack(Items.FISHING_ROD))
                .create(LootContextParamSets.FISHING);
        return table.getRandomItems(params);
    }
}
