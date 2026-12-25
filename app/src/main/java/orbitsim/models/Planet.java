package orbitsim.models;

import javafx.scene.shape.Circle;
import javafx.scene.paint.Color; 
import javafx.scene.shape.Ellipse;


public class Planet {
    private Circle sprite;
    private double xVelocity;
    private double yVelocity;
    private double increment;

    private double radius;
    private double angle;

    public Planet(double startX, double startY, Color color, double increment, double xVelocity, double yVelocity) {
        this.sprite = new Circle(15.0);
        
        this.sprite.setLayoutX(startX);
        this.sprite.setLayoutY(startY);
        this.sprite.setFill(color);

        double distanceX = startX - 400;
        double distanceY = startY - 300;

        this.angle = Math.atan2(distanceY, distanceX);
        this.radius = Math.sqrt(Math.pow(distanceX, 2) + Math.pow(distanceY, 2));
        this.increment = increment;
        this.xVelocity = xVelocity;
        this.yVelocity = yVelocity;

    }
    
    public Circle getView() {
        return this.sprite;
    }

    public void move() {
        this.sprite.setLayoutX(this.sprite.getLayoutX() + xVelocity);
        this.sprite.setLayoutY(this.sprite.getLayoutY() + yVelocity);
    }

    /**
     * Moves in an circular motion
     * 
     * @param centerX Sun
     * @param centerY Sun
     * 
     */
    public void circularOrbit(double centerX, double centerY) {
        this.sprite.setLayoutX(centerX + Math.cos(this.angle) * this.radius);
        this.sprite.setLayoutY(centerY + Math.sin(this.angle) * this.radius);

        this.angle += this.increment; 
    }

    public Ellipse createOrbit(double centerX, double centerY) {
        Ellipse orbit = new Ellipse(centerX, centerY, this.radius, this.radius);
        orbit.setFill(Color.TRANSPARENT);
        orbit.setStroke(Color.rgb(255, 255, 255, 0.3));
        orbit.setStrokeWidth(1.5);

        return orbit;

    }
}
    
    

