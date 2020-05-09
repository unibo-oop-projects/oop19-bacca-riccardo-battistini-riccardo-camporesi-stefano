package view.utils;

import java.util.List;
import java.util.Random;

import javafx.scene.paint.Color;

import static javafx.scene.paint.Color.GREEN;
import static javafx.scene.paint.Color.GREY;
import static javafx.scene.paint.Color.ORANGE;
import static javafx.scene.paint.Color.YELLOW;
import static javafx.scene.paint.Color.BLUE;
import static javafx.scene.paint.Color.RED;
import static javafx.scene.paint.Color.PURPLE;

/**
 * Utility class for handling colours and images.
 */
public final class ColorUtils {

    /**
     * A list of colours that will be used to represent vehicles. 
     */
    public static final List<Color> VEHICLE_COLOURS = 
            List.of(ORANGE, RED, PURPLE, BLUE, YELLOW);

    /**
     * A list of colours that will be used to represent traffic lights. 
     */
    public static final List<Color> TRAFFIC_LIGHT_COLOURS = 
            List.of(RED, YELLOW, GREEN, GREY);

    private ColorUtils() { }

    /**
     * Returns a random colour chosen from the given list.
     * @param colours the list from which colours can be picked
     * @return a random drawn colour
     */
    public static Color randomColorGenerator(final List<Color> colours) {
        final Random random = new Random();
        return colours.get(random.nextInt(colours.size()));
    }

}
