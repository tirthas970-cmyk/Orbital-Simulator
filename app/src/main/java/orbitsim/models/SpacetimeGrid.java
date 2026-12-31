package orbitsim.models;


import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.CullFace;
import javafx.scene.shape.DrawMode;
import javafx.scene.shape.MeshView;
import javafx.scene.shape.TriangleMesh;

public class SpacetimeGrid {
    private TriangleMesh grid;
    private int size = 60;
    private float spacing = 60f;
    private static final double SUN_MU = 750.0;      // Matches Planet.java
    private static final double C = 300.0;           // Matches Planet.java
    private static final double SUN_RADIUS = 50.0;   // Matches Sun.java
    private static final double VISUAL_SCALE = 15.0; // Vertical stretch so curvature is clearly visible

    private final double rS = (2.0 * SUN_MU) / (C * C);
    private final double zMax;

    private MeshView gridView;


     public SpacetimeGrid() {
        grid = new TriangleMesh();
         float offset = (size - 1) * spacing / 2.0f;

         double maxR = Math.hypot(offset, offset);
         // rim height of the funnel
         this.zMax = 2.0 * Math.sqrt(rS * Math.max(0.0, maxR - rS));
        // 50 by 50 
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                float gridX = x * spacing - offset;
                float gridY = y * spacing - offset;
                float gridZ = (float) findDip(gridX, gridY);

                grid.getPoints().addAll(gridX, gridY, gridZ);           }
        }

            grid.getTexCoords().addAll(0, 0); // need for no errors

            // create the triangles
            for (int a = 0; a < size - 1; a++) {
                for (int x = 0; x < size - 1; x++) {
                    int topLeft = a * size + x;
                    int topRight    = topLeft + 1;
                    int bottomLeft  = (a + 1) * size + x;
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

            }
        WritableImage glowImg = new WritableImage(1, 1);
        glowImg.getPixelWriter().setColor(0, 0, Color.rgb(0, 255, 255, 0.45));

        PhongMaterial gridMaterial = new PhongMaterial();
        gridMaterial.setSelfIlluminationMap(glowImg);

        gridView = new MeshView(grid);
        gridView.setDrawMode(DrawMode.LINE);
        gridView.setCullFace(CullFace.NONE);
        gridView.setMaterial(gridMaterial);
     }


    public MeshView getView() {
        return gridView;
    }


     public double findDip(double x, double y) {
double r = Math.hypot(x, y);
        double z;

        if (SUN_RADIUS > rS && r < SUN_RADIUS) {
            double capRadius = Math.sqrt((SUN_RADIUS * SUN_RADIUS * SUN_RADIUS) / rS);
            double zAtSurface = 2.0 * Math.sqrt(rS * (SUN_RADIUS - rS));
            double edgeHeight = Math.sqrt(capRadius * capRadius - SUN_RADIUS * SUN_RADIUS);
            z = zAtSurface + edgeHeight - Math.sqrt(capRadius * capRadius - r * r);
        } else {
            double safeR = Math.max(r, rS);
            z = 2.0 * Math.sqrt(rS * (safeR - rS));
        }

        return (zMax - z) * VISUAL_SCALE;
    
    }


}
