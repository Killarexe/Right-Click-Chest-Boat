package github.killarexe.right_click_chest_boat;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.AbstractChestBoat;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class RCCBMap {
  public static Map<EntityType<? extends @NotNull AbstractBoat>, EntityType<? extends @NotNull AbstractChestBoat>> ITEM_ENTITY_MAP = new HashMap<>();
}