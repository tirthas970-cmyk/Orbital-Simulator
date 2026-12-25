package orbitsim;

import javafx.animation.AnimationTimer;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import orbitsim.models.Planet;
import java.util.ArrayList;
import orbitsim.models.Sun;

public class SimulationEngine {
    private ArrayList<Planet> planets = new ArrayList<>();
    private AnimationTimer timer;
    double angle = 0;

    public SimulationEngine(Pane gamePane) {
  Planet mercury = new Planet(400, 250, Color.GRAY,      0.040,  4.08,  0.00); // Radius: 50
Planet venus   = new Planet(480, 300, Color.ORANGE,    0.025,  0.00,  3.54); // Radius: 80
Planet earth   = new Planet(290, 300, Color.BLUE,      0.018,  0.00, -2.58); // Radius: 110
Planet mars    = new Planet(400, 440, Color.RED,       0.012, -2.36,  0.00); // Radius: 140
Planet jupiter = new Planet(280, 175, Color.BROWN,     0.007,  1.10, -1.38); // Radius: ~173
Planet saturn  = new Planet(550, 160, Color.GOLD,      0.005,  1.10,  1.38); // Radius: ~205
Planet uranus  = new Planet(230, 465, Color.LIGHTBLUE, 0.003, -1.10, -1.38); // Radius: ~237
Planet neptune = new Planet(600, 480, Color.DARKBLUE,  0.002, -1.10,  1.38); // Radius: ~269


        planets.add(earth);
        planets.add(venus);
        planets.add(mercury);
        planets.add(mars);
        planets.add(jupiter);
        planets.add(saturn);
        planets.add(uranus);
        planets.add(neptune);

        Sun sun = new Sun(0, 0);
        sun.getView().layoutXProperty().bind(gamePane.widthProperty().divide(2));
        sun.getView().layoutYProperty().bind(gamePane.heightProperty().divide(2));        
        gamePane.getChildren().add(earth.getView());
        gamePane.getChildren().add(sun.getView());
        gamePane.getChildren().add(mercury.getView());
        gamePane.getChildren().add(venus.getView());
        gamePane.getChildren().add(neptune.getView());
        gamePane.getChildren().add(saturn.getView());
        gamePane.getChildren().add(uranus.getView());
        gamePane.getChildren().add(mars.getView());
        gamePane.getChildren().add(jupiter.getView());


    for (Planet p : planets) {
    Ellipse orbitLine = p.createOrbit(0,0 );
    orbitLine.centerXProperty().bind(gamePane.widthProperty().divide(2));
    orbitLine.centerYProperty().bind(gamePane.heightProperty().divide(2));
    gamePane.getChildren().add(0, orbitLine);
}


     this.timer = new AnimationTimer() {
    @Override
    public void handle(long now) {
        double centerX = gamePane.getWidth() / 2.0;
        double centerY = gamePane.getHeight() / 2.0;

        for (Planet p : planets) {
            p.circularOrbit(centerX, centerY);
        }
    }
};
    }

    public void start() {
        timer.start();
    }
}
