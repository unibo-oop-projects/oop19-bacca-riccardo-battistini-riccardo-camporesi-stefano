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

}
