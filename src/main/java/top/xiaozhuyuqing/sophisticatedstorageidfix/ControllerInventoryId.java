package top.xiaozhuyuqing.sophisticatedstorageidfix;

import com.simibubi.create.api.packager.InventoryIdentifier;
import net.createmod.catnip.math.BlockFace;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.p3pp3rf1y.sophisticatedcore.controller.ControllerBlockEntityBase;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageIOBlockEntity;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageInputBlockEntity;

import java.lang.ref.WeakReference;

final class ControllerInventoryId implements InventoryIdentifier {
	private final WeakReference<Level> levelRef;
	private final ResourceKey<Level> dimension;
	private final BlockPos controllerPos;

	ControllerInventoryId(Level level, BlockPos controllerPos) {
		levelRef = new WeakReference<>(level);
		dimension = level.dimension();
		this.controllerPos = controllerPos.immutable();
	}

	@Override
	public boolean contains(BlockFace face) {
		Level level = levelRef.get();
		if (level == null)
			return false;

		BlockPos pos = face.getPos();
		if (pos.equals(controllerPos))
			return level.getBlockEntity(pos) instanceof ControllerBlockEntityBase;

		BlockEntity blockEntity = level.getBlockEntity(pos);
		return blockEntity instanceof StorageIOBlockEntity io
				&& !(io instanceof StorageInputBlockEntity)
				&& io.getControllerPos().filter(controllerPos::equals).isPresent();
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof ControllerInventoryId other
				&& dimension.equals(other.dimension) && controllerPos.equals(other.controllerPos);
	}

	@Override
	public int hashCode() {
		return 31 * dimension.hashCode() + controllerPos.hashCode();
	}
}
