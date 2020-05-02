package controller.data;

import model.ModelConstraints.DirOfMovement;
import model.ModelConstraints.GeneratorType;

/**
 * This class holds all the parameters needed to create a vehicle.
 */
public final class VehicleData {

    private DirOfMovement sense;
    private int number;
    private GeneratorType generatorType;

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

    public GeneratorType getGeneratorType() {
            return generatorType;
    }

    public void setNumber(final int number) {
            this.number = number;
    }

    public void setGeneratorType(final GeneratorType generatorType) {
            this.generatorType = generatorType;
    }

    @Override
    public String toString() {
            return "VehicleData [sense=" + sense + ", number=" + number + ", generatorType=" + generatorType + "]";
    }

}
