package view.utils.images;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;

/**
 * This class allows to load images of tile or icons, store them and make them
 * available on request.
 *
 * This is a singleton.
 */
public class ImageManager {

    private static final ImageManager IMAGE_MANAGER = new ImageManager(new ImageCache(new ImageLoader()));
    private final ImageCache imageCache;

    public ImageManager(final ImageCache imageCache) {
        this.imageCache = imageCache;
    }

    public static ImageManager getImageLoaderInstance() {
        return IMAGE_MANAGER;
    }

    /**
     * Return an {@link Image} from the given tile type.
     *
     * @param tile the tile to be loaded
     * @return an {@link Image} corresponding to the type of tile requested
     */
    public Image getTileImage(final Tiles tile) {
        return this.imageCache.getTileImage(tile);
    }

    /**
     * Returns a {@link pixelReader} from the image loaded from the given type.
     *
     * @param tile the tile to be loaded
     * @return a {@link pixelReader} from the image loaded from the given type
     */
    public PixelReader getTileReader(final Tiles tile) {
        return this.getTileImage(tile).getPixelReader();
    }

    /**
     * @return a list of the icons to be used by the stage
     */
    public List<Image> getIconsList() {
        final List<Image> iconList = new ArrayList<>();
        for (final Icons s : Icons.class.getEnumConstants()) {
            iconList.add(new Image(ImageManager.class.getResourceAsStream(s.getPath())));
        }
        return iconList;
    }

}
