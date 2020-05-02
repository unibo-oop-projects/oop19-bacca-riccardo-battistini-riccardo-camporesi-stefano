package view.utils;

import javafx.scene.image.Image;

/**
 * Enumeration used to load an image taken from the folder src/main/resources.
 */
public enum ImageLoader {

    /**
     * 
     */
    ICON("carIcon.png"),

    /**
     * 
     */
    ROAD("tiles/pureRoad.png"),

    /**
     * 
     */
    ROADLEFTBORDER("tiles/pureRoad.png"),

    /**
     * 
     */
    ROADRIGHTBORDER("tiles/rightBorder.png"),

    /**
     * 
     */
    MIDROAD("tiles/midRoad.png"),

    /**
     * 
     */
    BACKGROUND("tiles/grass.png");

    private Image image;

    /** 
     * @param String name of the file
     */
    ImageLoader(final String name) {
        this.image = new Image(this.getClass().getClassLoader().getResourceAsStream(name));
    }

    /**
     * @return {@link Image}
     */
    public Image getImage() {
        return this.image;
    }
}
