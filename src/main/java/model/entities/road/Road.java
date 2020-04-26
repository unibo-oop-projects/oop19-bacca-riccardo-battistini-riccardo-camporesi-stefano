package model.entities.road;

import java.util.Map;
import java.util.Set;

public interface Road {

/**
 * 
 * create the road.
 */
  void createRoad();

  /**
   * 
   * @return  the road that was created.
   */
  Map<String, Set<Lane>> getRoads();
}
