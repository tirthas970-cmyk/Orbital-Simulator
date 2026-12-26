package orbitsim;

import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import orbitsim.models.Planet;
import orbitsim.models.Sun;

import java.util.ArrayList;

public class SimulationEngine {
    private ArrayList<Planet> planets = new ArrayList<>();
    private AnimationTimer timer;

    public SimulationEngine(Pane gamePane) {
        Group universe = new Group();
        universe.setManaged(false);
        universe.layoutXProperty().bind(gamePane.widthProperty().divide(2));
        universe.layoutYProperty().bind(gamePane.heightProperty().divide(2));
        gamePane.getChildren().add(universe);

        Planet mercury = new Planet(400, 257, Color.GRAY,      0.040,  4.08,  0.00);
        Planet venus   = new Planet(465, 300, Color.ORANGE,    0.025,  0.00,  3.23);
        Planet earth   = new Planet(322, 300, Color.BLUE,      0.018,  0.00, -2.75);
        Planet mars    = new Planet(400, 398, Color.RED,       0.012, -2.44,  0.00);
        Planet jupiter = new Planet(286, 182, Color.BROWN,     0.007,  1.58, -1.52);
        Planet saturn  = new Planet(546, 164, Color.GOLD,      0.005,  1.37,  1.47);
        Planet uranus  = new Planet(226, 469, Color.LIGHTBLUE, 0.003, -1.31, -1.35);
        Planet neptune = new Planet(600, 480, Color.DARKBLUE,  0.002, -1.18,  1.31);

        planets.add(earth);
        planets.add(venus);
        planets.add(mercury);
        planets.add(mars);
        planets.add(jupiter);
        planets.add(saturn);
        planets.add(uranus);
        planets.add(neptune);

        // Draw orbit rings first so they stay behind the Sun and planets
        for (Planet p : planets) {
            Ellipse orbitLine = p.createOrbit(0, 0);
            universe.getChildren().add(orbitLine);
        }

        Sun sun = new Sun(0, 0);
        universe.getChildren().add(sun.getView());

        for (Planet p : planets) {
            universe.getChildren().add(p.getView());
        }

        this.timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                for (Planet p : planets) {
                    p.enstienOrbit();
                }
            }
        };
    }

    public void start() {
        timer.start();
    }
}