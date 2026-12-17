package dev.bvengo.soundcontroller.client.ui;

import dev.bvengo.soundcontroller.client.render.GuiSprites;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

/** A narrated button with consumer-owned selected and focused sprites. */
public class SpriteButton extends Button {
    private final ButtonSprites sprites;
    private boolean selected;

    public SpriteButton(int x, int y, int width, int height, Component label,
            ButtonSprites sprites, OnPress onPress) {
        super(x, y, width, height, Objects.requireNonNull(label, "label"),
                Objects.requireNonNull(onPress, "onPress"), DEFAULT_NARRATION);
        this.sprites = Objects.requireNonNull(sprites, "sprites");
    }

    public boolean isSelected() {
        return selected;
    }

    /** Updates the visual state without invoking the action. */
    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    @Override
    //? if >=26.4 {
    public void extractContents(GuiGraphicsExtractor graphics) {
    //?} else {
    /*public void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    *///?}
        boolean highlighted = isHovered() || isFocused();

        GuiSprites.draw(graphics, sprites.select(selected, highlighted), getX(), getY(), width, height);
    }
}
