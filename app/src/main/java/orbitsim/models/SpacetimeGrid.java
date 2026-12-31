package orbitsim.models;

import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.DrawMode;
import javafx.scene.shape.MeshView;
import javafx.scene.shape.TriangleMesh;

public class SpacetimeGrid {
    private TriangleMesh grid;
    private int size = 50;
    private float spacing = 10f;


     public SpacetimeGrid() {
        grid = new TriangleMesh();

        // 50 by 50 
        for (int z = 0; z < size; z++) {
            for (int x = 0; x < size; x++) {
                grid.getPoints().addAll(x * spacing, 0f, z * spacing);
            }

            grid.getTexCoords().addAll(0, 0); // need for no errors

            // create the triangles
            for (int a = 0; a < size - 1; a++) {
                for (int x = 0; x < size - 1; x++) {
                    int topLeft = a * size + x;
                    int topRight    = topLeft + 1;
                    int bottomLeft  = (z + 1) * size + x;
                    int bottomRight = bottomLeft + 1;

                    grid.getFaces().addAll(
                    topLeft, 0,
                    bottomLeft, 0,
                    topRight, 0
                );

                 grid.getFaces().addAll(
                topRight, 0,
                bottomLeft, 0,
                bottomRight, 0
            );
                }

                MeshView gridView = new MeshView(grid); // wraps it in a object to render in screen
                gridView.setDrawMode(DrawMode.LINE);
                gridView.setMaterial(new PhongMaterial(Color.CYAN));

            }

        }

     }
}