package controller.data;

import constraints.DirOfMovement;

/**
 * This class holds all the parameters needed to create a vehicle.
 */
public final class VehicleGroupData {

    private DirOfMovement sense;
    private int number;

    public VehicleGroupData(final DirOfMovement sense, final int number) { 
        this.sense = sense;
        this.number = number;
    }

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
}
