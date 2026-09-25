package github.killarexe.right_click_chest_boat.resource;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.entity.EntityType;

import java.io.InputStream;
import java.io.InputStreamReader;

public record BoatToChestBoat(EntityType<?> boat, EntityType<?> chestBoat, boolean replace) {
    public static final Codec<BoatToChestBoat> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            EntityType.CODEC.fieldOf("boat").forGetter(BoatToChestBoat::boat),
            EntityType.CODEC.fieldOf("chest_boat").forGetter(BoatToChestBoat::chestBoat),
            Codec.BOOL.optionalFieldOf("replace", false).forGetter(BoatToChestBoat::replace)
    ).apply(instance, BoatToChestBoat::new));

    public static BoatToChestBoat fromInputStream(InputStream stream) throws IllegalStateException {
        return fromJson(JsonParser.parseReader(new InputStreamReader(stream)).getAsJsonObject());
    }

    public static BoatToChestBoat fromJson(JsonObject json) throws IllegalStateException {
        return CODEC.decode(JsonOps.INSTANCE, json).getOrThrow().getFirst();
    }
}
