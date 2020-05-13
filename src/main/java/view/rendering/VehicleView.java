package view.rendering;

import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;
import model.environment.Point;
import view.utils.ColorUtils;

/**
 * A vehicle that can draw itself on the image given.
 */
public class VehicleView {

    private Color color;
    private PixelWriter writer;
    private PixelReader pR; 
    private Point position;
    
    public VehicleView(final Point position, final PixelWriter pixelWriter) {
        this.color = ColorUtils.randomColorGenerator(ColorUtils.VEHICLE_COLOURS);
        this.pR = ColorUtils.coloredTile(this.color, cellWidth, cellHeight).getPixelReader();
        this.position = position;
        this.writer = pixelWriter;
    }

    /**
     * Tells the vehicle to draw itself.
     */
    public void draw(final int cellWidth, final int cellHeight) {
        if(vehicle.)
        PixelReader pR = ColorUtils.coloredTile(this.color, cellWidth, cellHeight).getPixelReader();
        
        flash();
        
        writer.setPixels(position.getX() * cellWidth,
                position.getY() * cellHeight, cellWidth, cellHeight, pR, 0, 0);
    }

    /**
     * If the vehicle is idle it should start to flash.
     */
    private void flash() {
        
    }
    /**
     * Tells the vehicle to update its current position.
     */
    public void updatePosition() {
        
    }

    /**
     * If the vehicle exits from the scenario it should reenter with a different color.
     */
    public void  updateColor() {
        this.color = ColorUtils.randomColorGenerator(ColorUtils.VEHICLE_COLOURS);
    }

}
