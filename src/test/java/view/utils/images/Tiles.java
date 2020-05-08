package view.utils.images;

import static view.utils.ViewConstraints.IMAGE_PATH;

/**
 * This enum lists the type of tiles, available to create the background, that the application will recognize.
 */
public enum Tiles {
    /**
     * 
     */
    ROAD("tiles/road.png"),

    /**
     * 
     */
    ROAD_LEFT_BORDER("tiles/road_left_border.png"),

    /**
     * 
     */
    ROAD_RIGHT_BORDER("tiles/road_right_border.png"),

    /**
     * 
     */
    MID_ROAD("tiles/mid_road.png"),

    /**
     * 
     */
    GRASS("tiles/grass.png");

    private final String path;

    Tiles(final String path) {
        this.path = path;
    }

     /**
     * Returns the path for the tile stored on the disk.
     * @return the path.
     */
    public String getPath() {
        return IMAGE_PATH + this.path;
    }
}
