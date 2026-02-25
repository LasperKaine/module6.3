package model;

public class Pet {
    private double x;
    private double y;
    private double targetX;
    private double targetY;
    private boolean moving = false;

    public Pet(double startX, double startY) {
        this.x = startX;
        this.y = startY;
        this.targetX = startX;
        this.targetY = startY;
    }

    public void setTarget(double targetX, double targetY) {
        this.targetX = targetX;
        this.targetY = targetY;
        moving = true;
    }

    public void stopMoving() {
        moving = false;
    }

    public void moveTowardsTarget(double speed) {
        if (!moving) return;

        double dx = targetX - x;
        double dy = targetY - y;
        double distance = Math.sqrt(dx*dx + dy*dy);

        if (distance < speed) {
            x = targetX;
            y = targetY;
            moving = false;
            return;
        }

        x += dx / distance * speed;
        y += dy / distance * speed;
    }

    public double getX() { return x; }
    public double getY() { return y; }
}