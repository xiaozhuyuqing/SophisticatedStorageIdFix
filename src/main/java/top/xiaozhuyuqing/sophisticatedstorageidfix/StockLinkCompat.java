package top.xiaozhuyuqing.sophisticatedstorageidfix;

import com.simibubi.create.api.packager.InventoryIdentifier;
import net.createmod.catnip.math.BlockFace;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.p3pp3rf1y.sophisticatedcore.controller.ControllerBlockEntityBase;
import net.p3pp3rf1y.sophisticatedstorage.block.LimitedBarrelBlock;
import net.p3pp3rf1y.sophisticatedstorage.block.ShulkerBoxBlock;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageIOBlockEntity;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageInputBlockEntity;
import net.p3pp3rf1y.sophisticatedstorage.init.ModBlocks;
import org.slf4j.Logger;

import javax.annotation.Nullable;

public final class StockLinkCompat {
	private StockLinkCompat() {
	}

	public static void register(Logger logger) {
		InventoryIdentifier.Finder finder = StockLinkCompat::find;
		register(logger, ModBlocks.CONTROLLER.get(), finder);
		register(logger, ModBlocks.STORAGE_IO.get(), finder);
		register(logger, ModBlocks.STORAGE_OUTPUT.get(), finder);
		InventoryIdentifier.REGISTRY.registerProvider(StockLinkCompat::finderForBlock);
	}

	@Nullable
	static InventoryIdentifier.Finder finderForBlock(Block block) {
		if (block instanceof LimitedBarrelBlock || block instanceof ShulkerBoxBlock)
			return (level, state, face) -> new InventoryIdentifier.Single(face.getPos());
		return null;
	}

	private static void register(Logger logger, Block block, InventoryIdentifier.Finder finder) {
		if (InventoryIdentifier.REGISTRY.get(block) != null) {
			logger.info("Create inventory identifier already registered for {}, skipping", BuiltInRegistries.BLOCK.getKey(block));
			return;
		}

		InventoryIdentifier.REGISTRY.register(block, finder);
		logger.info("Registered Create inventory identifier for {}", BuiltInRegistries.BLOCK.getKey(block));
	}

	private static InventoryIdentifier find(Level level, BlockState state, BlockFace face) {
		BlockPos pos = face.getPos();
		return idFor(level, pos, level.getBlockEntity(pos));
	}

	static InventoryIdentifier idFor(Level level, BlockPos facePos, BlockEntity blockEntity) {
		if (blockEntity instanceof ControllerBlockEntityBase)
			return new ControllerInventoryId(level, facePos);

		if (blockEntity instanceof StorageInputBlockEntity)
			return null;

		if (blockEntity instanceof StorageIOBlockEntity io && io.getControllerPos().isPresent())
			return new ControllerInventoryId(level, io.getControllerPos().get());

		return null;
	}
}
