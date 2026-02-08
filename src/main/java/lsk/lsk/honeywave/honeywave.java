package lsk.lsk.honeywave;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.bus.api.IEventBus;

@Mod(honeywave.MODID)
public class honeywave {
    public static final String MODID = "honeywave";
    public static final Logger LOGGER = LogUtils.getLogger();

    public honeywave(ModContainer modContainer, IEventBus modEventBus) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modEventBus.addListener(this::onConfigLoad);
    }

    private void onConfigLoad(ModConfigEvent event) {
        if (event.getConfig().getSpec() == Config.SPEC) {
            LOGGER.info("Honeywave mod loaded - Milk effect removal: " + Config.MILK_REMOVES_EFFECTS.get());
        }
    }
}