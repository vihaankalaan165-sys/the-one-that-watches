package dev.qube.the_one_that_watches_95d5eec;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.block.Blocks;

/**
 * GameTests run headless by Qube's gametest tool, which starts the server with
 * -Dfabric-api.gametest. Register test classes under the "fabric-gametest"
 * entrypoint in fabric.mod.json.
 */
public class TheOneThatWatches95d5eecGameTests implements FabricGameTest {
	@GameTest(template = EMPTY_STRUCTURE)
	public void placesBlock(GameTestHelper helper) {
		BlockPos pos = new BlockPos(1, 2, 1);
		helper.setBlock(pos, Blocks.STONE);
		helper.assertBlockPresent(Blocks.STONE, pos);
		helper.succeed();
	}
}
