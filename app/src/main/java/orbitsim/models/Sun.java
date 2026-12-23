package orbitsim.models;

import javafx.scene.shape.Circle;
import javafx.scene.paint.Color; 


public class Sun {
    private Circle sprite;

    public Sun(double centerX, double centerY) {
        this.sprite = new Circle(30);
        
        this.sprite.setLayoutX(centerX);;
        this.sprite.setLayoutY(centerY);
        this.sprite.setFill(Color.YELLOW);
    }
    
    public Circle getView() {
        return this.sprite;
    }

}


    
    

