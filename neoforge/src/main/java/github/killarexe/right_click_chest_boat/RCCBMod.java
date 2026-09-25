package github.killarexe.right_click_chest_boat;

import github.killarexe.right_click_chest_boat.resource.RCCBResourceListener;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;

@Mod(RCCB.MOD_ID)
public class RCCBMod {
    public RCCBMod(IEventBus bus, ModContainer container) {
        RCCB.init();
        NeoForge.EVENT_BUS.addListener(this::addReloadListeners);
    }

    private void addReloadListeners(AddServerReloadListenersEvent event) {
        event.addListener(RCCB.id("boat_chest_boat"), new RCCBResourceListener());
    }
}