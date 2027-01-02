package orbitsim.models;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Polyline;
import javafx.scene.shape.Sphere;

public class Planet {
    private  Sphere sprite;
    private double xVelocity;
    private double yVelocity;
    private double zVelocity;
    private double increment;
    private double distanceX;
    private double distanceY;
    private double distanceZ;

    private double radius;
    private double angle;
    private final double mu = 750; // Sun's gravity
    private final double c = 300;   // Speed of light (controls Einstein warping)
    private double size;
    private Polyline orbitTrail = new Polyline();
    private Group orbitTrail1 = new Group();


  public Planet(double startX, double startY, double startZ, double size, Color color,
              double increment, double xVelocity, double yVelocity, double zVelocity) {
    this.distanceX = startX;
    this.distanceY = startY;
    this.distanceZ = startZ;
    this.size = size;

    this.sprite = new Sphere(size);
    this.sprite.setTranslateX(this.distanceX);
    this.sprite.setTranslateY(this.distanceY);
    this.sprite.setTranslateZ(this.distanceZ);
    this.sprite.setMaterial(new PhongMaterial(color));

    this.angle = Math.atan2(distanceY, distanceX);
    this.radius = Math.sqrt(
        distanceX * distanceX + distanceY * distanceY + distanceZ * distanceZ
    );
    this.increment = increment;
    this.xVelocity = xVelocity;
    this.yVelocity = yVelocity;
    this.zVelocity = zVelocity;

}

    public Sphere getView() {
        return this.sprite;
    }

    public void move() {
        this.distanceX += xVelocity;
        this.distanceY += yVelocity;
        this.distanceZ += zVelocity;
        this.sprite.setTranslateX(this.distanceX);
        this.sprite.setTranslateY(this.distanceY);
        this.sprite.setTranslateZ(this.distanceZ);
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
        this.radius = Math.sqrt(
            distanceX * distanceX + distanceY * distanceY + distanceZ * distanceZ
        );        if (this.radius < 5.0) return;

        double hx = distanceY * zVelocity - distanceZ * yVelocity;
        double hy = distanceZ * xVelocity - distanceX * zVelocity;
        double hz = distanceX * yVelocity - distanceY * xVelocity;
        double hSquared = hx * hx + hy * hy + hz * hz;        
        double accel = (-mu / (this.radius * this.radius))
            * (1 + (3 * hSquared) / (c * c * this.radius * this.radius));

        this.xVelocity += accel * (distanceX / this.radius);
        this.yVelocity += accel * (distanceY / this.radius);
        this.zVelocity += accel * (distanceZ / this.radius);
        this.move();
    }

    public Ellipse createOrbit(double centerX, double centerY) {
        Ellipse orbit = new Ellipse(centerX, centerY, this.radius, this.radius);
        orbit.setFill(Color.TRANSPARENT);
        orbit.setStroke(Color.rgb(255, 255, 255, 0.3));
        orbit.setStrokeWidth(1.5);

        return orbit;
    }

    //public Polyline createOrbit() {
       // orbitTrail.setStroke(Color.rgb(255, 255, 255, 0.3));
        //orbitTrail.setStrokeWidth(1.5);
        //return orbitTrail;
// }

 public Group createOrbit() {
    return orbitTrail1;
 }

public void updateOrbitTrail(double centerX, double centerY) {
    double screenX = centerX + this.distanceX;
    double screenY = centerY + this.distanceY;
    
    orbitTrail.getPoints().addAll(screenX, screenY);

    if (orbitTrail.getPoints().size() > 600) {
        orbitTrail.getPoints().remove(0, 2);
}
}

/** 3D */
public void updateOrbitTrail(double centerX, double centerY, double centerZ) {
    Sphere dot = new Sphere(this.size * 0.2 ); 
    dot.setMaterial(new PhongMaterial(Color.WHITE));
    dot.setTranslateX(centerX + this.distanceX);
    dot.setTranslateY(centerY + this.distanceY);
    dot.setTranslateZ(centerZ);

    if (orbitTrail1.getChildren().size() >= 250) {
        orbitTrail1.getChildren().remove(0);
    }
    orbitTrail1.getChildren().add(dot); }


public double getDistanceX() { return distanceX; }
public double getDistanceY() { return distanceY; }
public double getDistanceZ() { return distanceZ; }
public double getSize() { return size; }

}