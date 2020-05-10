package model.environment.cell;

import model.environment.Point;
import constraints.CellConstraints;

/**
 * 
 */
public class CellImpl implements Cell {
 
    private Point position;
    private CellConstraints typecell;

    /**
     * 
     * @param type
     * @param pos
     */
    public CellImpl(final CellConstraints type) {
        this.typecell = type;
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public Point getPosition() {

    return this.position;
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public void setPosition(final Point point) {
        this.position = point;
    }

    /**
     *  {@inheritDoc}
     */
    @Override
    public CellConstraints getType() {

    return this.typecell;
    }


    public final int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((position == null) ? 0 : position.hashCode());
        result = prime * result + ((typecell == null) ? 0 : typecell.hashCode());
        return result;
    }

    @Override
    public final boolean equals(final Object obj) {

        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        CellImpl other = (CellImpl) obj;
        if (position == null) {
            if (other.position != null) {
                return false;
            }
        } else if (!position.equals(other.position)) {
            return false;
        }
        if (typecell != other.typecell) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "CellImpl [position=" + position + ", typecell=" + typecell + "]";
    }

    public final void setType(final CellConstraints type) {
        this.typecell = type;
    }


}
