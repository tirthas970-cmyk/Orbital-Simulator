package orbitsim;

import javafx.animation.AnimationTimer;
import javafx.scene.AmbientLight;
import javafx.scene.Group;
import javafx.scene.PointLight;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Polyline;
import orbitsim.models.Planet;
import orbitsim.models.SpacetimeGrid;
import orbitsim.models.Sun;

import java.util.ArrayList;

public class SimulationEngine {
    private ArrayList<Planet> planets = new ArrayList<>();
    private AnimationTimer timer;
    private SpacetimeGrid spacetimeGrid = new SpacetimeGrid();

    public SimulationEngine(Group universe) {
        PointLight sunLight = new PointLight(Color.WHITE); 
        AmbientLight ambient = new AmbientLight(Color.rgb(40, 40, 40));
        universe.getChildren().addAll(sunLight, ambient);
Planet mercury = new Planet(   0,  -85, 0,  5, Color.GRAY,      0.040,  2.90,  0.00,  0.36);
Planet venus   = new Planet( 130,    0, 0,  8, Color.ORANGE,    0.025,  0.00,  2.35, -0.14);
Planet earth   = new Planet(-180,    0, 0,  9, Color.BLUE,      0.018,  0.00, -2.00,  0.00);
Planet mars    = new Planet(   0,  235, 0,  6, Color.RED,       0.012, -1.75,  0.00,  0.06);
Planet jupiter = new Planet(-255, -255, 0, 22, Color.BROWN,     0.007,  1.00, -1.00, -0.03);
Planet saturn  = new Planet( 354, -354, 0, 19, Color.GOLD,      0.005,  0.85,  0.85,  0.05);
Planet uranus  = new Planet(-467,  467, 0, 13, Color.LIGHTBLUE, 0.003, -0.74, -0.74, -0.02);
Planet neptune = new Planet( 580,  580, 0, 13, Color.DARKBLUE,  0.002, -0.66,  0.66,  0.03);
        planets.add(earth);
        planets.add(venus);
        planets.add(mercury);
        planets.add(mars);
        planets.add(jupiter);
        planets.add(saturn);
        planets.add(uranus);
        planets.add(neptune);

        for (Planet p : planets) {
            Group orbitLine = p.createOrbit();
            universe.getChildren().add(orbitLine);
        }

        Sun sun = new Sun(0, 0);
        double sunZ = spacetimeGrid.findDip(0, 0) - 50;
        sun.getView().setTranslateZ(sunZ);
        sunLight.setTranslateZ(sunZ);
        universe.getChildren().add(sun.getView());
        universe.getChildren().add(spacetimeGrid.getView());


        for (Planet p : planets) {
            universe.getChildren().add(p.getView());
        }

        this.timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                for (Planet p : planets) {
                    p.enstienOrbit();
                    double surfaceZ = spacetimeGrid.findDip(p.getDistanceX(), p.getDistanceY());
                    p.getView().setTranslateZ(surfaceZ - p.getSize());
                    p.updateOrbitTrail(0, 0, surfaceZ - p.getSize()); 
                }
            }
        };
    }

    public void start() {
        timer.start();
    }
}