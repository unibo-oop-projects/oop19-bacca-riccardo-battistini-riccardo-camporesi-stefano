package view.utils;

import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

import org.apache.commons.lang3.tuple.Pair;

import javafx.scene.image.Image;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

import static javafx.scene.paint.Color.GREEN;
import static javafx.scene.paint.Color.GREY;
import static javafx.scene.paint.Color.ORANGE;
import static javafx.scene.paint.Color.YELLOW;
import static javafx.scene.paint.Color.BLUE;
import static javafx.scene.paint.Color.RED;
import static javafx.scene.paint.Color.PURPLE;
import static javafx.scene.paint.Color.CYAN;
import static javafx.scene.paint.Color.AZURE;

/**
 * Utility class for handling colours and images.
 */
public final class ColorUtils {

    /**
     * A list of colours that will be used to represent vehicles.
     */
    public static final List<Color> VEHICLE_COLOURS = List.of(ORANGE, CYAN, PURPLE, BLUE, AZURE);

    /**
     * A list of colours that will be used to represent traffic lights.
     */
    public static final List<Color> TRAFFIC_LIGHT_COLOURS = List.of(RED, YELLOW, GREEN, GREY);

    private ColorUtils() {
    }

    /**
     * Returns a random colour chosen from the given list.
     * 
     * @param colours the list from which colours can be picked
     * @return a random drawn colour
     */
    public static Color randomColorGenerator(final List<Color> colours) {
        final Random random = new Random();
        return colours.get(random.nextInt(colours.size()));
    }

    /**
     * Creates an image of the chosen color. (can be made better,
     * this is more useful when reading from an image not entirely
     * made of the same color)
     * 
     * @param color of the image
     * @param width of the image
     * @param height of the image
     * @return the new colored tile
     */
    public static Image coloredTile(final Color color, final int width, final int height) {
        WritableImage tile = new WritableImage(width, height);
        PixelWriter writer = tile.getPixelWriter();

        IntStream.range(0, height)
        .boxed()
        .flatMap(x -> IntStream.range(0, width).boxed().map(y -> Pair.of(x, y)))
        .forEach(p -> {
            if (p.getKey() != 0 || p.getValue() != 0) {
                writer.setColor(p.getLeft(), p.getRight(), color);
            } else {
                writer.setColor(p.getLeft(), p.getRight(), Color.GREEN);
            }
        });
        
        

        return tile;
    }

    public static Image randomColoredTile(final int width, final int height) {
        return coloredTile(randomColorGenerator(VEHICLE_COLOURS), height, height);
    }

}
