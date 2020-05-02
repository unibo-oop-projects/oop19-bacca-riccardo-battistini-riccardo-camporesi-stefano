package view.utils;

import java.util.EnumMap;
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

import model.environment.Point;
import model.environment.cell.Cell.Type;

/**
 * Utility class for handling colours and images.
 */
public final class ColorsUtils {


    /**
     * The height of the visual representation of a cell.
     */
    public static final int CELLHEIGHT = 8;

    /**
     * The width of the visual representation of a cell.
     */
    public static final int CELLWIDTH = 8;

    /**
     * A list of colours that will be used to represent entities. 
     */
    public static final List<Color> COLOURS = List.of(ORANGE, RED, PURPLE, BLUE, YELLOW);

    /**
     * A map to associate each type of cell to a colour.
     */
    public static final EnumMap<Type, Color> TYPE_TO_COLOR = new EnumMap<Type, Color>(Type.class) {

        /**
         * 
         */
        private static final long serialVersionUID = -7063313937288153002L;

    {
            this.put(Type.CONNECTION, GREY);
            this.put(Type.CROSSROAD, GREY);
            this.put(Type.END, GREY);
            this.put(Type.START, GREY);
            this.put(Type.SIMPLE, GREEN);
    }};

    private ColorsUtils() { }

    /**
     * Returns a random colour chosen from the given list.
     * @param colours the list from which colours can be picked
     * @return a random drawn colour
     */
    public static Color randomColorGenerator(final List<Color> colours) {
        Random random = new Random();
        return colours.get(random.nextInt(colours.size()));
    }

    /**
     * Returns the colour associated with the given type of cell.
     * @param type of the cell to convert 
     * @return the colour corresponding to the type chosen
     */
    public static Color typeToColor(final Type type) {
        return TYPE_TO_COLOR.get(type);
    }

    /**
     * Returns the point from which the drawing of a rectangle of pixels should start to represent a cell.
     * @param point of the model grid in which is the cell to draw
     * @return the upper-left point from which the drawing of a 8x8 cell of pixels should begin
     */
    public static Point cellToPixel(final Point point) {
        return Point.of(
                    point.getX() * CELLWIDTH,
                    point.getY() * CELLHEIGHT
                );
    }

}
