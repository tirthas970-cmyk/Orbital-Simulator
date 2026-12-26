package orbitsim;

import javafx.animation.AnimationTimer;
import javafx.scene.AmbientLight;
import javafx.scene.Group;
import javafx.scene.PointLight;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import orbitsim.models.Planet;
import orbitsim.models.Sun;

import java.util.ArrayList;

public class SimulationEngine {
    private ArrayList<Planet> planets = new ArrayList<>();
    private AnimationTimer timer;

    public SimulationEngine(Group universe) {
        PointLight sunLight = new PointLight(Color.WHITE); 
        AmbientLight ambient = new AmbientLight(Color.rgb(40, 40, 40));
        universe.getChildren().addAll(sunLight, ambient);
Planet mercury = new Planet(400, 257, 0, Color.GRAY,      0.040,  4.08,  0.00,  0.50);
Planet venus   = new Planet(465, 300, 0, Color.ORANGE,    0.025,  0.00,  3.23, -0.20);
Planet earth   = new Planet(322, 300, 0, Color.BLUE,      0.018,  0.00, -2.75,  0.00);
Planet mars    = new Planet(400, 398, 0, Color.RED,       0.012, -2.44,  0.00,  0.15);
Planet jupiter = new Planet(286, 182, 0, Color.BROWN,     0.007,  1.58, -1.52, -0.10);
Planet saturn  = new Planet(546, 164, 0, Color.GOLD,      0.005,  1.37,  1.47,  0.20);
Planet uranus  = new Planet(226, 469, 0, Color.LIGHTBLUE, 0.003, -1.31, -1.35, -0.15);
Planet neptune = new Planet(600, 480, 0, Color.DARKBLUE,  0.002, -1.18,  1.31,  0.10);
        planets.add(earth);
        planets.add(venus);
        planets.add(mercury);
        planets.add(mars);
        planets.add(jupiter);
        planets.add(saturn);
        planets.add(uranus);
        planets.add(neptune);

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