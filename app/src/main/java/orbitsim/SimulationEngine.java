package orbitsim;

import javafx.animation.AnimationTimer;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import orbitsim.models.Planet;
import java.util.ArrayList;
import orbitsim.models.Sun;

public class SimulationEngine {
    private double lastCenterX = -1;
    private double lastCenterY = -1;
    private ArrayList<Planet> planets = new ArrayList<>();
    private AnimationTimer timer;

    public SimulationEngine(Pane gamePane) {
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
            Ellipse orbitLine = p.createOrbit(0, 0);
            orbitLine.centerXProperty().bind(gamePane.widthProperty().divide(2));
            orbitLine.centerYProperty().bind(gamePane.heightProperty().divide(2));
            gamePane.getChildren().add(0, orbitLine);
        }

        this.timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double centerX = gamePane.getWidth() / 2.0;
                double centerY = gamePane.getHeight() / 2.0;

                if (centerX <= 0 || centerY <= 0) return;

                if (lastCenterX < 0) {
                    for (Planet p : planets) {
                        p.shiftPosition(centerX - 400.0, centerY - 300.0);
                    }
                } else if (centerX != lastCenterX || centerY != lastCenterY) {
                    double deltaX = centerX - lastCenterX;
                    double deltaY = centerY - lastCenterY;
                    for (Planet p : planets) {
                        p.shiftPosition(deltaX, deltaY);
                    }
                }

                lastCenterX = centerX;
                lastCenterY = centerY;

                for (Planet p : planets) {
                    p.enstienOrbit(centerX, centerY);
                }
            }
        };
    }

    public void start() {
        timer.start();
    }
}
