package view.utils.images;

import javafx.scene.image.Image;

public final class ImageLoader {

    /**
     * Return an {@link Image} from the given tile type.
     * 
     * @param tile the image to be loaded
     * @return the tile image loaded from the disk
     */
    public Image getTileImage(final Tiles tile) {
        return new Image(ImageLoader.class.getResourceAsStream(tile.getPath()));
    }
}
