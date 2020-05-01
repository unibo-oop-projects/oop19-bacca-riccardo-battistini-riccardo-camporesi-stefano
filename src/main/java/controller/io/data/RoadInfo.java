package controller.io.data;

import javax.validation.constraints.Size;

import org.checkerframework.checker.nullness.qual.NonNull;

import controller.io.validation.ValueOfEnum;
import model.ModelConstraints;
import model.ModelConstraints.DirOfMovement;
import model.ModelConstraints.Obstacles;

public final class RoadInfo {

    @NonNull
    private String name;

    @Size(min = ModelConstraints.MINLANESPERROAD, max = ModelConstraints.MAXLANESPERROAD, 
            message = "The value representing the number of allowed lanes must be comprised between {min} and {max}")
    private int lanesNumber;

    @ValueOfEnum(enumClass = ModelConstraints.DirOfMovement.class, message = "it must be any of {enumClass}")
    private DirOfMovement sense;

    @ValueOfEnum(enumClass = ModelConstraints.Obstacles.class, message = "it must be any of {enumClass}")
    private String obstacles;

    private RoadInfo() { }

    public String getName() {
            return name;
    }

    public int getLanesNumber() {
            return lanesNumber;
    }

    public DirOfMovement getSense() {
            return sense;
    }

    public String getObstacles() {
            return obstacles;
    }

    public void setName(final String name) {
            this.name = name;
    }

    public void setLanesNumber(final int lanesNumber) {
            this.lanesNumber = lanesNumber;
    }

    public void setSense(final DirOfMovement sense) {
            this.sense = sense;
    }

    public void setObstacles(final String obstacles) {
            this.obstacles = obstacles;
    }

    @Override
    public String toString() {
            return "RoadInfo [name=" + name + ", lanesNumber=" + lanesNumber + ", sense=" + sense + ", obstacles="
                            + obstacles + "]";
    }


}
