package model.parameters;

import constraints.DirOfMovement;

/**
 * This class holds all the parameters needed to create a group of vehicles.
 */
public final class VehicleGroupData {

    private DirOfMovement sense;
    private int number;

    private VehicleGroupData() { }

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
