package com.phantomwing.calamari.forge.gametest;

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
