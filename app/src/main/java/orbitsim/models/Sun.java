package orbitsim.models;

import javafx.scene.shape.Sphere;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial; 


public class Sun {
    private Sphere sprite;

    public Sun(double centerX, double centerY) {
        this.sprite = new Sphere(50);
        WritableImage glow = new WritableImage(1, 1);
        glow.getPixelWriter().setColor(0, 0, Color.YELLOW);
        PhongMaterial sunMat = new PhongMaterial(Color.YELLOW);
        sunMat.setSelfIlluminationMap(glow);
        sprite.setMaterial(sunMat);
        
        this.sprite.setLayoutX(centerX);;
        this.sprite.setLayoutY(centerY);
    }
    
    public Sphere getView() {
        return this.sprite;
    }

}


    
    

