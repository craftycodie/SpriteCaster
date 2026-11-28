package gg.codie.spritecaster;

import java.awt.image.BufferedImage;

public class SpriteAtlasBuilder {
    private SpriteAtlas.Sprite[][] sprites = new SpriteAtlas.Sprite[16][16];
    private int rowCount = 16;
    private int colCount = 16;
    private int minimumSpriteSize = 1;

    public SpriteAtlasBuilder setRowCount(int rowCount) {
        this.rowCount = rowCount;
        sprites = new SpriteAtlas.Sprite[rowCount][colCount];
        return this;
    }

    public SpriteAtlasBuilder setColCount(int colCount) {
        this.colCount = colCount;
        sprites = new SpriteAtlas.Sprite[rowCount][colCount];
        return this;
    }

    // Smallest cell size the atlas may use, for textures the game can only draw at a fixed size.
    public SpriteAtlasBuilder setMinimumSpriteSize(int minimumSpriteSize) {
        this.minimumSpriteSize = minimumSpriteSize;
        return this;
    }

    public SpriteAtlasBuilder registerSprite(BufferedImage sprite, int row, int column) {
        return registerSprite(sprite, row, column, 1, 1);
    }

    /** Registers a sprite that covers colSpan x rowSpan cells, such as a painting. */
    public SpriteAtlasBuilder registerSprite(BufferedImage sprite, int row, int column, int colSpan, int rowSpan) {
        if (sprite != null) {
            // Animated sprites are tall strips of frames, we only take the first frame.
            int frameHeight = Math.min(sprite.getHeight(), sprite.getWidth() * rowSpan / colSpan);
            sprites[row - 1][column - 1] = new SpriteAtlas.Sprite(
                    sprite.getSubimage(0, 0, sprite.getWidth(), frameHeight), colSpan, rowSpan);
        }
        return this;
    }

    public SpriteAtlas build() {
        // Cells take the resolution of the most detailed sprite, so no sprite loses detail.
        return new SpriteAtlas(sprites, rowCount, colCount, Math.max(minimumSpriteSize, highestCellResolution()));
    }

    private int highestCellResolution() {
        int highest = 0;
        for (SpriteAtlas.Sprite[] row : sprites) {
            for (SpriteAtlas.Sprite sprite : row) {
                if (sprite != null) highest = Math.max(highest, sprite.image.getWidth() / sprite.colSpan);
            }
        }
        return highest > 0 ? highest : 16;
    }
}
