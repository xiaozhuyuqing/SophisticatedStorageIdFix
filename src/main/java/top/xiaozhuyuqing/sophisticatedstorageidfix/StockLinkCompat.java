package top.xiaozhuyuqing.sophisticatedstorageidfix;

import com.simibubi.create.api.packager.InventoryIdentifier;
import net.createmod.catnip.math.BlockFace;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.p3pp3rf1y.sophisticatedcore.controller.ControllerBlockEntityBase;
import net.p3pp3rf1y.sophisticatedstorage.block.ControllerBlock;
import net.p3pp3rf1y.sophisticatedstorage.block.LimitedBarrelBlock;
import net.p3pp3rf1y.sophisticatedstorage.block.ShulkerBoxBlock;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageIOBlock;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageIOBlockEntity;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageInputBlockEntity;
import org.slf4j.Logger;

import javax.annotation.Nullable;

public final class StockLinkCompat {
	private StockLinkCompat() {
	}

	public static void register(Logger logger) {
		InventoryIdentifier.REGISTRY.registerProvider(StockLinkCompat::finderForBlock);
		logger.info("Registered Create inventory identifier provider for Sophisticated Storage");
	}

	@Nullable
	static InventoryIdentifier.Finder finderForBlock(Block block) {
		if (block instanceof ControllerBlock || block instanceof StorageIOBlock)
			return (level, state, face) -> idFor(level, face.getPos(), level.getBlockEntity(face.getPos()));

		if (block instanceof LimitedBarrelBlock || block instanceof ShulkerBoxBlock)
			return (level, state, face) -> new InventoryIdentifier.Single(face.getPos());

		return null;
	}

	@Nullable
	static InventoryIdentifier idFor(Level level, BlockPos facePos, BlockEntity blockEntity) {
		if (blockEntity instanceof ControllerBlockEntityBase)
			return new ControllerInventoryId(level, facePos);

		if (blockEntity instanceof StorageInputBlockEntity)
			return null;

		if (blockEntity instanceof StorageIOBlockEntity io)
			return io.getControllerPos().map(controllerPos -> new ControllerInventoryId(level, controllerPos)).orElse(null);

		return null;
	}
}
