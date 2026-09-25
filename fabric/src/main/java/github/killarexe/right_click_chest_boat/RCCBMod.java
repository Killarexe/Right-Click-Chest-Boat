package github.killarexe.right_click_chest_boat;

import github.killarexe.right_click_chest_boat.resource.RCCBResourceListener;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.server.packs.PackType;

public class RCCBMod implements ModInitializer {
    @Override
    public void onInitialize() {
        RCCB.init();
        ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(RCCB.id("boat_chest_boat"), new RCCBResourceListener());
    }
}
