package controller.io.data;

import javax.validation.constraints.Size;

import controller.io.validation.ValueOfEnum;
import model.ModelConstraints;
import model.ModelConstraints.DirOfMovement;
import model.ModelConstraints.GeneratorType;

public final class VehicleInfo {

    @ValueOfEnum(enumClass = ModelConstraints.DirOfMovement.class, message = "it must be any of {enumClass}")
    private DirOfMovement sense;

    @Size(min = ModelConstraints.MINLANESPERROAD, max = ModelConstraints.MAXLANESPERROAD, 
            message = "The value representing the number of allowed lanes must be comprised between {min} and {max}")
    private int number;

    @ValueOfEnum(enumClass = ModelConstraints.GeneratorType.class, message = "it must be any of {enumClass}")
    private String generatorType;

    private VehicleInfo() { }

    public DirOfMovement getSense() {
            return sense;
    }

    public void setSense(final DirOfMovement sense) {
            this.sense = sense;
    }

    public int getNumber() {
            return number;
    }

    public String getGeneratorType() {
            return generatorType;
    }

    public void setNumber(final int number) {
            this.number = number;
    }

    public void setGeneratorType(final String generatorType) {
            this.generatorType = generatorType;
    }

    @Override
    public String toString() {
            return "VehicleInfo [sense=" + sense + ", number=" + number + ", generatorType=" + generatorType + "]";
    }

}
