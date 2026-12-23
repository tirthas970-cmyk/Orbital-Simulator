package orbitsim;

import javafx.animation.AnimationTimer;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import orbitsim.models.Planet;
import java.util.ArrayList;
import orbitsim.models.Sun;

public class SimulationEngine {
    private ArrayList<Planet> planets = new ArrayList<>();
    private AnimationTimer timer;
    double angle = 0;

    public SimulationEngine(Pane gamePane) {
    Planet mercury = new Planet(400, 240, Color.GRAY, 0.040,  4.08,  0.00);
    Planet venus   = new Planet(480, 300, Color.ORANGE, 0.025,  0.00,  3.54);
    Planet earth   = new Planet(250, 300, Color.BLUE,  0.018,  0.00, -2.58);
    Planet mars    = new Planet(400, 480, Color.RED,   0.012, -2.36,  0.00);
    Planet jupiter = new Planet(150, 100, Color.BROWN, 0.007,  1.10, -1.38);
    Planet saturn  = new Planet(650, 100, Color.GOLD,   0.005,  1.10,  1.38);
    Planet uranus  = new Planet(150, 500, Color.LIGHTBLUE, 0.003, -1.10, -1.38);
    Planet neptune = new Planet(650, 500, Color.DARKBLUE,  0.002, -1.10,  1.38);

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
