package controller.io;

public final class ModelConstraints {

    /**
     * 
     */
    public static final int MINGRIDHEIGTH = 25;

    /**
     * 
     */
    public static final int MAXGRIDHEIGTH = 100;

    /**
     * 
     */
    public static final int MINGRIDWIDTH = 25;

    /**
     * 
     */
    public static final int MAXGRIDWIDTH = 100;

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

    public enum Weather {
        /**
         *
         */
        SUNNY, 

        /**
         * 
         */
        FOGGY,

        /**
         * 
         */
        RAINY;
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
