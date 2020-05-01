package model;

public final class ModelConstraints {

    /**
     * 
     */
    public static final int AREAOFCONTROL = 15;

    /**
     * 
     */
    public static final int CONST_ACCELERATION = 1;

    /**
     * 
     */
    public static final int MINVELOCITY = 0;

 

    /**
     * 
     */
    public static final int MAXVELOCITY = 10;
    /**
     * 
     */

    /**
     * 
     */
    public static final int GRIDHEIGTH = 100;

    /**
     * 
     */
    public static final int GRIDWIDTH = 100;

    /**
     * 
     */
    public static final int MINROADS = 1;

    /**
     * 
     */
    public static final int MAXROADS = 4;

    /**
     * 
     */
    public static final int MINTRAFFICLIGHTS = 1;

    /**
     * 
     */
    public static final int MAXTRAFFICLIGHTS = 4;

    /**
     * 
     */
    public static final int MINTOTALCARS = 4;

    /**
     * 
     */
    public static final int MAXTOTALCARS = 60;

    /**
     * 
     */
    public static final int MINLANESPERROAD = 1;

    /**
     * 
     */
    public static final int MAXLANESPERROAD = 2;


    public enum Weather {
        /**
         * edges weight = 1
         */
        SUNNY,

        /**
         * edges weight = 2
         */
        CLOUDY,

        /**
         * edges weight = 3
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

    public enum Obstacles {
        /**
         * 
         */
        NONE,

        /**
         * 
         */
        WORK,

        /**
         * 
         */
        DISCONNECTED;
    }

    private ModelConstraints() { }
}
