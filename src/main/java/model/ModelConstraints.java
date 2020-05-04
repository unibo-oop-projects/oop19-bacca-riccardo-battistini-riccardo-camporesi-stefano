package model;

public final class ModelConstraints {

    /**
     * 
     */
    public static final int GREEN_DEFAULT_DURATION = 5;

    /**
     * 
     */
    public static final int YELLOW_DEFAULT_DURATION = 5;

    /**
     * 
     */
    public static final int RED_DEFAULT_DURATION = 5;
    
    /**
     * 
     */
    public static final int AREA_OF_CONTROL = 15;

    /**
     * 
     */
    public static final int CONST_ACCELERATION = 1;

    /**
     * 
     */
    public static final int MIN_VELOCITY = 0;

    /**
     * 
     */
    public static final int MAX_VELOCITY = 10;

    /**
     * 
     */
    public static final int GRID_HEIGTH = 100;

    /**
     * 
     */
    public static final int GRID_WIDTH = 100;

    /**
     * 
     */
    public static final int MIN_ROADS = 1;

    /**
     * 
     */
    public static final int MAX_ROADS = 4;

    /**
     * 
     */
    public static final int MIN_TRAFFICLIGHTS = 1;

    /**
     * 
     */
    public static final int MAX_TRAFFICLIGHTS = 4;

    /**
     * 
     */
    public static final int MIN_TOTALCARS = 4;

    /**
     * 
     */
    public static final int MAX_TOTALCARS = 60;

    /**
     * 
     */
    public static final int MIN_LANES_PER_ROAD = 1;

    /**
     * 
     */
    public static final int MAX_LANES_PER_ROAD = 2;


    public enum Weather {
        /**
         * edges weight = 1.
         */
        SUNNY,

        /**
         * edges weight = 2.
         */
        CLOUDY,

        /**
         * edges weight = 3.
         */
        RAINY;
    }

    public enum DirOfMovement {
        /**
         * 
         */
        NORTH_SOUTH, 

        /**
         * 
         */
        SOUTH_NORTH, 

        /**
         * 
         */
        EAST_WEST, 

        /**
         * 
         */
        WEST_EAST; 
    }

    public enum GeneratorType {
        /**
         * 
         */
        SPARSE,

        /**
         * 
         */
        BULK;
    }

    public enum StartingPhase {
        /**
         * 
         */
        GREEN, 

        /**
         * 
         */
        RED;
    }

    private ModelConstraints() { }
}
