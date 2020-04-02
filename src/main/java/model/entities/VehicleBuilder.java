package model.entities;

import org.apache.commons.lang3.tuple.Pair;

public class VehicleBuilder {

    private static final int MAXVEL = 5;
    private static final int MAXACC = 4;

    private int velocity;
    private int acceleration;
    private Pair<Integer, Integer> pos;
    private int areaOfControl;

    /**
     * 
     * @param x coordinate x of the vehicle
     * @param y coordinate y of the vehicle
     * @return the position of the vehicle
     */
    public VehicleBuilder setPosition(final int x, final int y) {
      this.pos = Pair.of(x, y);
      return this;
    }

    /**
     * 
     * @param acc the vehicle acceleration
     * @return this acceleration
     */
    public VehicleBuilder setAcceleration(final int acc) {
     this.acceleration = acc;
     return this;
    }

    /**
     * 
     * @param vel the vehicle velocity 
     * @return this velocity
     */
    public VehicleBuilder setVelocity(final int vel) {
     this.velocity = vel;
     return this;
    }

    /**
     * 
     * @param areaOfC represents sight of the driver
     * @return this areaOfControl
     */
    public VehicleBuilder setAreaOfControl(final int areaOfC) {
      this.areaOfControl = areaOfC;
      return this;
    }

    /**
     * 
     * @return a Vehicle
     */
    public Vehicle build() {
        return new VehicleImpl(velocity, acceleration, areaOfControl, pos);
    }
}
