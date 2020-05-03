package model.environment;

/**
 * A point representing a position in {@code (x,y)} coordinate space,
 * specified in integer precision.
 */
public final class Point implements PointInterface {

    private final int x;
    private final int y;

    private Point(final int x, final int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns an instance of Point2D.
     * @param x the X coordinate
     * @param y the Y coordinate
     * @return sad
     */
    public static Point of(final int x, final int y) {
        return new Point(x, y);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getX() {
        return x;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point translateX(final int x) {
        return Point.of(this.x + x, y);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getY() {
        return y;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point translateY(final int y) {
        return Point.of(x, this.y + y);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point getPosition() {
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point translatePosition(final int x, final int y) {
        return Point.of(this.x + x, this.y + y);
    }

}
