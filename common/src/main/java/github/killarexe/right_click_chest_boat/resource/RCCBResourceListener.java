package github.killarexe.right_click_chest_boat.resource;

import com.llamalad7.mixinextras.lib.semver.util.UnexpectedElementException;
import github.killarexe.right_click_chest_boat.RCCB;
import github.killarexe.right_click_chest_boat.RCCBMap;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.AbstractChestBoat;

import java.io.InputStream;
import java.rmi.UnexpectedException;
import java.util.Set;

public class RCCBResourceListener implements ResourceManagerReloadListener {
    private void applyBoatToChestBoat(BoatToChestBoat boatToChestBoat) {
        if (boatToChestBoat.replace() && RCCBMap.ITEM_ENTITY_MAP.containsKey(boatToChestBoat.boat())) {
            RCCBMap.ITEM_ENTITY_MAP.replace((EntityType<? extends AbstractBoat>) boatToChestBoat.boat(), (EntityType<? extends AbstractChestBoat>) boatToChestBoat.chestBoat());
        } else {
            RCCBMap.ITEM_ENTITY_MAP.put((EntityType<? extends AbstractBoat>) boatToChestBoat.boat(), (EntityType<? extends AbstractChestBoat>) boatToChestBoat.chestBoat());
        }
    }

    @Override
    public void onResourceManagerReload(ResourceManager resourceManager) {
        RCCBMap.ITEM_ENTITY_MAP.clear();
        Set<Identifier> locations = resourceManager.listResources("boat_chest_boat", path -> path.toString().endsWith(".json")).keySet();
        for (Identifier location : locations) {
            try (InputStream stream = resourceManager.open(location)) {
                BoatToChestBoat boatToChestBoat = BoatToChestBoat.fromInputStream(stream);
                if (!boatToChestBoat.boat().getBaseClass().isAssignableFrom(AbstractBoat.class)) {
                    throw new UnexpectedException("EntityType " + boatToChestBoat.boat().getDescriptionId() + " is not Boat.");
                }
                if (!boatToChestBoat.chestBoat().getBaseClass().isAssignableFrom(AbstractChestBoat.class)) {
                    throw new UnexpectedException("EntityType " + boatToChestBoat.boat().getDescriptionId() + " is not Chest Boat.");
                }
                applyBoatToChestBoat(boatToChestBoat);
            } catch (Exception e) {
                RCCB.LOGGER.error("Failed to load a boat_chest_boat resource json at location \"{}\"\n\t{}", location, e);
            }
        }
    }
}
