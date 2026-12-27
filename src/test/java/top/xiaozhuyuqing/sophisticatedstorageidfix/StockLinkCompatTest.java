package top.xiaozhuyuqing.sophisticatedstorageidfix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;

import com.simibubi.create.api.packager.InventoryIdentifier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.p3pp3rf1y.sophisticatedcore.controller.ControllerBlockEntityBase;
import net.p3pp3rf1y.sophisticatedstorage.block.StorageIOBlockEntity;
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

		InventoryIdentifier controllerId = StockLinkCompat.idFor(level, controllerPos, controller);
		InventoryIdentifier ioId = StockLinkCompat.idFor(level, ioPos, io);

		assertEquals(controllerId, ioId);
		assertEquals(controllerId.hashCode(), ioId.hashCode());
	}

	@Test
	void disconnectedIoPortFallsBackToSingleBlockId() {
		Level level = mock(Level.class);
		when(level.dimension()).thenReturn(Level.OVERWORLD);
		BlockPos ioPos = new BlockPos(11, 64, 21);
		StorageIOBlockEntity io = mock(StorageIOBlockEntity.class);
		when(io.getControllerPos()).thenReturn(Optional.empty());

		InventoryIdentifier ioId = StockLinkCompat.idFor(level, ioPos, io);

		assertEquals(new InventoryIdentifier.Single(ioPos), ioId);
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
}
