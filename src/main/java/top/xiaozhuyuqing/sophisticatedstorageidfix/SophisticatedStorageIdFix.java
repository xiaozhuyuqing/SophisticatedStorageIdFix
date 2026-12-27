package top.xiaozhuyuqing.sophisticatedstorageidfix;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(SophisticatedStorageIdFix.MOD_ID)
public class SophisticatedStorageIdFix {
	public static final String MOD_ID = "sophisticatedstorageidfix";
	public static final Logger LOGGER = LogUtils.getLogger();

	public SophisticatedStorageIdFix(IEventBus modBus) {
		modBus.addListener(this::commonSetup);
	}

	private void commonSetup(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			if (ModList.get().isLoaded("sophisticatedstorage"))
				StockLinkCompat.register(LOGGER);
		});
	}
}
