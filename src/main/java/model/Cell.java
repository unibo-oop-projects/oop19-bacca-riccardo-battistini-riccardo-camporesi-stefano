package model;

import org.apache.commons.lang3.tuple.Pair;

public interface Cell {

 enum Type {

   SIMPLE, START, END, CROSSROAD, CONNECTION
 }
 
 /**
  * 
  * @return the position of the cell
  */
 Pair<Integer, Integer> getPosition();
 
 /**
  * 
  * @return the type of the cell
  */
 Type getType();
 
}
