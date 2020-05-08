package controller.data;

import constraints.DirOfMovement;

/**
 * This class holds all the parameters needed to create a vehicle.
 */
public final class VehicleData {

    private DirOfMovement sense;
    private int number;

    private VehicleData() { }

    public DirOfMovement getSense() {
            return sense;
    }

    public void setSense(final DirOfMovement sense) {
            this.sense = sense;
    }

    public int getNumber() {
            return number;
    }

    public void setNumber(final int number) {
            this.number = number;
    }

    @Override
    public String toString() {
        return "VehicleData [sense=" + sense + ", number=" + number + "]";
    }

    /**
     * @return a new VehicleData instance
     */
    public static VehicleData getInstance() {
        return VehicleDataHolder.INSTANCE;
    }

    /**
     * @create a new RoadData instance
     */
    private static class VehicleDataHolder {
        private static final VehicleData INSTANCE = new VehicleData();
    }

}
