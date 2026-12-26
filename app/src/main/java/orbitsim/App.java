package orbitsim;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.SceneAntialiasing;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        Group universe = new Group();
        SimulationEngine engine = new SimulationEngine(universe);

        Scene scene = new Scene(universe, 800, 600, true, SceneAntialiasing.BALANCED);
        scene.setFill(Color.BLACK);

        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setNearClip(1);
        camera.setFarClip(5000);
        camera.setTranslateZ(-900);
        scene.setCamera(camera);

        Rotate rotateX = new Rotate(-55, Rotate.X_AXIS);
        Rotate rotateY = new Rotate(0, Rotate.Y_AXIS);
        universe.getTransforms().addAll(rotateX, rotateY);

        final double[] anchor = new double[2];
        scene.setOnMousePressed(e -> {
            anchor[0] = e.getSceneX();
            anchor[1] = e.getSceneY();
        });
        scene.setOnMouseDragged(e -> {
            rotateY.setAngle(rotateY.getAngle() + (e.getSceneX() - anchor[0]) * 0.4);
            rotateX.setAngle(rotateX.getAngle() - (e.getSceneY() - anchor[1]) * 0.4);
            anchor[0] = e.getSceneX();
            anchor[1] = e.getSceneY();
        });
        scene.setOnScroll(e -> {
            camera.setTranslateZ(camera.getTranslateZ() + e.getDeltaY());
        });

        stage.setScene(scene);
        stage.show();
        engine.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}