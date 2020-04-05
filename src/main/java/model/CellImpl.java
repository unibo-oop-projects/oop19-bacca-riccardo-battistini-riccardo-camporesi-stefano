package model;

import org.apache.commons.lang3.tuple.Pair;

public class CellImpl implements Cell {
 
private Pair<Integer, Integer> position;
private Type typecell;

public CellImpl(final Type type, final Pair<Integer, Integer> pos) {

  this.typecell = type;
  this.position = pos;
}

/**
 *  {@inheritDoc}
 */
@Override
public Pair<Integer, Integer> getPosition() {

 return this.position;
}

/**
 *  {@inheritDoc}
 */
@Override
public Type getType() {

 return this.typecell;
}

/**
 *  {@inheritDoc}
 */
@Override
public void setType(final Type type) {
 
    this.typecell = type;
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
/**
 * 
 */
@Override
public String toString() {
    return "CellImpl [position=" + position + ", typecell=" + typecell + "]";
}

}
