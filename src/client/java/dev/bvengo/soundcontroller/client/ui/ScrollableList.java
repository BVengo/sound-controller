package dev.bvengo.soundcontroller.client.ui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;

/** A top-aligned, bounded row list with an inset scrollbar and public entry operations. */
public class ScrollableList<E extends ContainerObjectSelectionList.Entry<E>> extends ContainerObjectSelectionList<E> {
    private final int preferredRowWidth;
    private final int horizontalMargin;
    private final int scrollbarInset;

    public ScrollableList(Minecraft minecraft, int width, int height, int y,
            int rowHeight, int preferredRowWidth, int horizontalMargin, int scrollbarInset) {
        super(minecraft, width, height, y, rowHeight);
        this.preferredRowWidth = preferredRowWidth;
        this.horizontalMargin = horizontalMargin;
        this.scrollbarInset = scrollbarInset;
        centerListVertically = false;
    }

    @Override
    public int getRowWidth() {
        return Math.min(preferredRowWidth, Math.max(0, width - horizontalMargin));
    }

    @Override
    protected int scrollBarX() {
        return Math.min(super.scrollBarX(), getRight() - scrollbarInset);
    }

    public void addWidgetEntry(E entry) {
        addEntry(entry);
    }

    @Override
    public void clearEntries() {
        super.clearEntries();
    }
}
