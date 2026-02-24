package model;

/**
 * Model: stores current position and target and moves toward target with fixed speed.
 */
public class Pet {
    private double x;
    private double y;
    private double targetX;
    private double targetY;
    private static final double SPEED = 2.5; // pixels per frame

    public Pet(double startX, double startY) {
        this.x = startX;
        this.y = startY;
        this.targetX = startX;
        this.targetY = startY;
    }

    public synchronized double getX() {
        return x;
    }

    public synchronized double getY() {
        return y;
    }

    public synchronized void setTarget(double tx, double ty) {
        this.targetX = tx;
        this.targetY = ty;
    }

    /**
     * Move towards the target by at most SPEED pixels.
     * Must be called periodically (e.g. from a background thread).
     *
     * @return true if still moving (not yet reached target), false if reached target
     */
    public synchronized boolean moveTowardsTarget() {
        double dx = targetX - x;
        double dy = targetY - y;
        double dist = Math.hypot(dx, dy);

        if (dist <= SPEED || dist == 0.0) {
            // Reached or very close
            x = targetX;
            y = targetY;
            return false;
        }

        // Normalize and step
        x += SPEED * dx / dist;
        y += SPEED * dy / dist;
        return true;
    }

    public synchronized void setPosition(double px, double py) {
        this.x = px;
        this.y = py;
        this.targetX = px;
        this.targetY = py;
    }
}