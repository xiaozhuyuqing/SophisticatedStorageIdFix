package top.xiaozhuyuqing.sophisticatedstorageidfix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;

import com.simibubi.create.api.packager.InventoryIdentifier;
import net.createmod.catnip.math.BlockFace;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.p3pp3rf1y.sophisticatedcore.controller.ControllerBlockEntityBase;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageIOBlockEntity;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageInputBlockEntity;
import org.junit.jupiter.api.Test;

class StockLinkCompatTest {
	@Test
	void controllerAndConnectedIoPortShareTheSameInventoryId() {
		Level level = mock(Level.class);
		when(level.dimension()).thenReturn(Level.OVERWORLD);
		BlockPos controllerPos = new BlockPos(10, 64, 20);
		BlockPos ioPos = new BlockPos(11, 64, 20);

		ControllerBlockEntityBase controller = mock(ControllerBlockEntityBase.class);
		StorageIOBlockEntity io = mock(StorageIOBlockEntity.class);
		when(io.getControllerPos()).thenReturn(Optional.of(controllerPos));
		when(level.getBlockEntity(controllerPos)).thenReturn(controller);
		when(level.getBlockEntity(ioPos)).thenReturn(io);

		InventoryIdentifier controllerId = StockLinkCompat.idFor(level, controllerPos, controller);
		InventoryIdentifier ioId = StockLinkCompat.idFor(level, ioPos, io);

		assertEquals(controllerId, ioId);
		assertEquals(controllerId.hashCode(), ioId.hashCode());
		assertTrue(controllerId.contains(new BlockFace(controllerPos, Direction.UP)));
		assertTrue(controllerId.contains(new BlockFace(ioPos, Direction.UP)));
	}

	@Test
	void disconnectedIoPortHasNoInventoryId() {
		Level level = mock(Level.class);
		BlockPos ioPos = new BlockPos(11, 64, 21);
		StorageIOBlockEntity io = mock(StorageIOBlockEntity.class);
		when(io.getControllerPos()).thenReturn(Optional.empty());

		assertNull(StockLinkCompat.idFor(level, ioPos, io));
	}

	@Test
	void differentControllersUseDifferentIds() {
		Level level = mock(Level.class);
		when(level.dimension()).thenReturn(Level.OVERWORLD);
		BlockPos firstControllerPos = new BlockPos(10, 64, 20);
		BlockPos secondControllerPos = new BlockPos(30, 64, 20);

		StorageIOBlockEntity firstIo = mock(StorageIOBlockEntity.class);
		when(firstIo.getControllerPos()).thenReturn(Optional.of(firstControllerPos));
		StorageIOBlockEntity secondIo = mock(StorageIOBlockEntity.class);
		when(secondIo.getControllerPos()).thenReturn(Optional.of(secondControllerPos));

		InventoryIdentifier firstId = StockLinkCompat.idFor(level, new BlockPos(11, 64, 20), firstIo);
		InventoryIdentifier secondId = StockLinkCompat.idFor(level, new BlockPos(31, 64, 20), secondIo);

		assertNotEquals(firstId, secondId);
	}

	@Test
	void inputPortIsExcludedFromNetworkId() {
		Level level = mock(Level.class);
		when(level.dimension()).thenReturn(Level.OVERWORLD);
		BlockPos controllerPos = new BlockPos(10, 64, 22);
		BlockPos inputPos = new BlockPos(12, 64, 22);
		StorageInputBlockEntity input = mock(StorageInputBlockEntity.class);
		when(level.getBlockEntity(inputPos)).thenReturn(input);

		assertNull(StockLinkCompat.idFor(level, inputPos, input));

		ControllerInventoryId controllerId = new ControllerInventoryId(level, controllerPos);
		assertFalse(controllerId.contains(new BlockFace(inputPos, Direction.UP)));
	}
}
