package com.phantomwing.calamari.neoforge.gametest;

import com.phantomwing.calamari.item.ModItems;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Raw calamari pulled up while fishing, in place of some of the cod. */
public final class CalamariFishingGameTest {
    private static final int CASTS = 2000;

    private CalamariFishingGameTest() {
    }

    /**
     * About one cod in ten comes up as raw calamari. A hook rolls the root fishing table and the cod comes
     * from the fish table nested in it, so a replacement aimed at the nested table never sees a catch.
     */
    public static void fishingCatchesCalamari(GameTestHelper helper) {
        int calamari = 0;
        int cod = 0;
        for (int i = 0; i < CASTS; i++) {
            for (ItemStack stack : TestCompat.fish(helper)) {
                if (stack.is(ModItems.CALAMARI.get())) {
                    calamari += stack.getCount();
                } else if (stack.is(Items.COD)) {
                    cod += stack.getCount();
                }
            }
        }
        // About 100 calamari and 900 cod in 2000 casts.
        if (calamari == 0 || calamari * 3 > cod) {
            TestCompat.fail(helper, "Expected about one cod in ten pulled up as raw calamari over " + CASTS
                    + " casts, got " + calamari + " calamari and " + cod + " cod");
        } else {
            helper.succeed();
        }
    }
}
