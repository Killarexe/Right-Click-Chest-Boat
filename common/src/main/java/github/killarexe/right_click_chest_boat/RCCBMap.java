package github.killarexe.right_click_chest_boat;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.AbstractChestBoat;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class RCCBMap {
  public static final Map<EntityType<? extends @NotNull AbstractBoat>, EntityType<? extends @NotNull AbstractChestBoat>> ITEM_ENTITY_MAP = Map.of(
          EntityTypes.ACACIA_BOAT, EntityTypes.ACACIA_CHEST_BOAT,
          EntityTypes.BIRCH_BOAT, EntityTypes.BIRCH_CHEST_BOAT,
          EntityTypes.DARK_OAK_BOAT, EntityTypes.DARK_OAK_CHEST_BOAT,
          EntityTypes.CHERRY_BOAT, EntityTypes.CHERRY_CHEST_BOAT,
          EntityTypes.OAK_BOAT, EntityTypes.OAK_CHEST_BOAT,
          EntityTypes.JUNGLE_BOAT, EntityTypes.JUNGLE_CHEST_BOAT,
          EntityTypes.SPRUCE_BOAT, EntityTypes.SPRUCE_CHEST_BOAT,
          EntityTypes.MANGROVE_BOAT, EntityTypes.MANGROVE_CHEST_BOAT,
          EntityTypes.PALE_OAK_BOAT, EntityTypes.PALE_OAK_CHEST_BOAT,
          EntityTypes.BAMBOO_RAFT, EntityTypes.BAMBOO_CHEST_RAFT
  );
}