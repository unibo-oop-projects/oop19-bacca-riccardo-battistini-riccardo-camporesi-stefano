package model.environment.cell;

import model.environment.Point;

/**
 *
 */
public interface Cell {

    /**
     * 
     */
    enum Type {

        SIMPLE, START, END, CROSSROAD, CONNECTION
    }

    /**
     * 
     * @return the position of the cell
     */
    Point getPosition();

    /**
     * 
     * @param point position of the cell
     */
    void setPosition(Point point);

    /**
     * 
     * @return the type of the cell
     */
    Type getType();

    /**
     * 
     * @param type set the type of the cell
     */
    void setType(Type type);

}
