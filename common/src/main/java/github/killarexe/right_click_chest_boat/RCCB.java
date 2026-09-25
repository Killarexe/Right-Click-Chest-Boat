package github.killarexe.right_click_chest_boat;

import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RCCB {
	public static final String MOD_ID = "right_click_chest_boat";
	public static final String MOD_NAME = "Right Click Chest Boat";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

	public static void init() {
		LOGGER.info("Right Click Chest Boat initialized!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}