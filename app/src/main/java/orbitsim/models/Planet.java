package orbitsim.models;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;

public class Planet {
    private Circle sprite;
    private double xVelocity;
    private double yVelocity;
    private double increment;
    private double distanceX;
    private double distanceY;

    private double radius;
    private double angle;
    private final double mu = 720; // Sun's gravity
    private final double c = 60;   // Speed of light (controls Einstein warping)

    public Planet(double startX, double startY, Color color, double increment, double xVelocity, double yVelocity) {
        this.distanceX = startX - 400.0;
        this.distanceY = startY - 300.0;

        this.sprite = new Circle(15.0);
        this.sprite.setLayoutX(this.distanceX);
        this.sprite.setLayoutY(this.distanceY);
        this.sprite.setFill(color);

        this.angle = Math.atan2(distanceY, distanceX);
        this.radius = Math.hypot(distanceX, distanceY);
        this.increment = increment;
        this.xVelocity = xVelocity;
        this.yVelocity = yVelocity;
    }

    public Circle getView() {
        return this.sprite;
    }

    public void move() {
        this.distanceX += xVelocity;
        this.distanceY += yVelocity;
        this.sprite.setLayoutX(this.distanceX);
        this.sprite.setLayoutY(this.distanceY);
    }

    /**
     * Moves in a circular motion
     *
     * @param centerX Sun X (0 inside universe)
     * @param centerY Sun Y (0 inside universe)
     */
    public void circularOrbit(double centerX, double centerY) {
        this.distanceX = centerX + Math.cos(this.angle) * this.radius;
        this.distanceY = centerY + Math.sin(this.angle) * this.radius;
        this.sprite.setLayoutX(this.distanceX);
        this.sprite.setLayoutY(this.distanceY);

        this.angle += this.increment;
    }

    /**
     * Calculates the x and y velocity using Einstein's equations
     */
    public void enstienOrbit() {
        this.radius = Math.hypot(distanceX, distanceY);
        if (this.radius < 5.0) return;

        double h = (this.distanceX * yVelocity) - (this.distanceY * xVelocity);
        double accel = (-mu / (this.radius * this.radius))
                * (1 + (3 * h * h) / (c * c * this.radius * this.radius));

        this.xVelocity += accel * (distanceX / this.radius);
        this.yVelocity += accel * (distanceY / this.radius);

        this.move();
    }

    public Ellipse createOrbit(double centerX, double centerY) {
        Ellipse orbit = new Ellipse(centerX, centerY, this.radius, this.radius);
        orbit.setFill(Color.TRANSPARENT);
        orbit.setStroke(Color.rgb(255, 255, 255, 0.3));
        orbit.setStrokeWidth(1.5);

        return orbit;
    }
}