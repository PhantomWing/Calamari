package com.phantomwing.calamari.neoforge.gametest;

import net.minecraft.gametest.framework.GameTestHelper;

import java.util.List;
import java.util.function.Consumer;

/**
 * Every game test on this line. A test is its body and its entry here: how the list is registered changed
 * at 1.21.5, which belongs to {@link GameTestRegistration} alone, so adding or porting a test never touches
 * a registration class or a JSON.
 */
public final class GameTests {
    public static final List<Test> ALL = List.of(
            test("village_fisher_yields_calamari", CalamariLootGameTest::villageFisherYieldsCalamari),
            test("fisherman_gift_yields_calamari", CalamariLootGameTest::fishermanGiftYieldsCalamari),
            test("buried_treasure_yields_cooked_calamari", CalamariLootGameTest::buriedTreasureYieldsCookedCalamari),
            test("cat_morning_gift_yields_calamari", CalamariLootGameTest::catMorningGiftYieldsCalamari),
            test("guardian_drops_calamari", CalamariLootGameTest::guardianDropsCalamari),
            test("cat_treats_calamari_as_food", CalamariCatFoodGameTest::catTreatsCalamariAsFood),
            test("cooking_recipes_are_loaded", CalamariRecipeGameTest::cookingRecipesAreLoaded),
            test("fisherman_has_no_duplicate_calamari_trades",
                    CalamariVillagerTradeGameTest::fishermanHasNoDuplicateCalamariTrades),
            test("nautilus_eats_calamari", CalamariNautilusFoodGameTest::nautilusEatsCalamari),
            test("fishing_catches_calamari", CalamariFishingGameTest::fishingCatchesCalamari));

    private GameTests() {
    }

    private static Test test(String name, Consumer<GameTestHelper> body) {
        return new Test(name, body, "empty", 200);
    }

    /** One test: its id in the mod's namespace, its body, the structure it runs in and its time limit. */
    public record Test(String name, Consumer<GameTestHelper> body, String structure, int maxTicks) {
        public Test maxTicks(int ticks) {
            return new Test(name, body, structure, ticks);
        }
    }
}
