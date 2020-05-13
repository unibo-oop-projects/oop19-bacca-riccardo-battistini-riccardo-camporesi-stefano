package view.utils;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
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
import model.entities.trafficlight.TrafficLight.Phase;

/**
 * Utility class for handling colours and images.
 */
public final class ColorUtils {

    /**
     * A list of colours that will be used to represent vehicles.
     */
    public static final List<Color> VEHICLE_COLOURS = List.of(ORANGE, PURPLE);

    /**
     * A list of colours that will be used to represent traffic lights.
     */
    public static final List<Color> TRAFFIC_LIGHT_COLOURS = List.of(RED, YELLOW, GREEN, GREY);

    /**
     * 
     */
    public static final EnumMap<Phase, Color> PHASE_TO_COLOR = new EnumMap<Phase, Color>(Phase.class) {

        /**
         * 
         */
        private static final long serialVersionUID = -7063313937288153002L;

    {
            this.put(Phase.GREEN, GREEN);
            this.put(Phase.RED, RED);
            this.put(Phase.YELLOW, YELLOW);
    }};

    private static int index;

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

        Set<Integer> excludes = polishBorders(width, height);

        IntStream.range(0, height)
        .boxed()
        .flatMap(x -> IntStream.range(0, width).boxed().map(y -> Pair.of(x, y)))
        .forEach(p -> {
            if (excludes.contains(p.getKey()) || excludes.contains(p.getValue())) {
                writer.setColor(p.getLeft(), p.getRight(), Color.rgb(64, 64, 64));
            } else {
                writer.setColor(p.getLeft(), p.getRight(), color);
            }
        });

        return tile;
    }

    /**
     * This method is used to improve the visual appearance of the vehicles.
     * @return a set containing the number representing the borders that should
     * be drawn in a way that make the vehicle seem smaller.
     */
    private static Set<Integer> polishBorders(final int width, final int height) {
        Set<Integer> excludes = new HashSet<>();

        final int borderThickness = 3;

        for (int i = 0; i < borderThickness; i++) {
             excludes.add(i);
        }

        for (int i = width - borderThickness; i < width; i++) {
            excludes.add(i);
        }

        return excludes;

    }

    public static Image randomColoredTile(final List<Color> colorList, final int width, final int height) {
        return coloredTile(randomColorGenerator(VEHICLE_COLOURS), width, height);
    }

    public static Image sequentialColoredTile(final List<Color> colorList, final int width, final int height) {
        index++;
        return coloredTile(colorList.get((index + 1) % colorList.size()), width, height);
    }

    /**
     * @param phase the phase to be associated
     * @return the color associated to the phase
     */
    public static Color mapPhaseToColor(final Phase phase) {
        return PHASE_TO_COLOR.get(phase);
    }

}
