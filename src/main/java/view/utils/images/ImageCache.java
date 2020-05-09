package view.utils.images;

import java.util.EnumMap;
import java.util.Map;

import javafx.scene.image.Image;

public class ImageCache {

    private final ImageLoader imageLoader;
    private final Map<Tiles, Image> tileMap;

    public ImageCache(final ImageLoader imageLoader) {
        this.imageLoader = imageLoader;
        this.tileMap = new EnumMap<>(Tiles.class);
    }

    /**
     * Return a cached {@link Image} from the given tile type. If the image was not
     * yet cached caches it.
     * 
     * @param tile The tile to be loaded
     * @return An {@link Image} corresponding to the type of tile requested
     */
    public Image getTileImage(final Tiles tile) {
        this.tileMap.computeIfAbsent(tile, k -> this.imageLoader.getTileImage(tile));
        return this.tileMap.get(tile);
    }
}
