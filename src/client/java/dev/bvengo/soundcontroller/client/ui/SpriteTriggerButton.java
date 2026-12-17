package dev.bvengo.soundcontroller.client.ui;

import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/** Activates on mouse release inside the button, or immediately for keyboard activation. */
public class SpriteTriggerButton extends SpriteButton {
    public SpriteTriggerButton(int x, int y, int width, int height, Component label,
            ButtonSprites sprites, OnPress onPress) {
        super(x, y, width, height, label, sprites, onPress);
    }

    @Override
    public void onPress(InputWithModifiers input) {
        if (input instanceof MouseButtonEvent) {
            setSelected(true);
        } else {
            onPress.onPress(this);
        }
    }

    @Override
    public void onRelease(MouseButtonEvent event) {
        boolean activate = isSelected() && active && isMouseOver(event.x(), event.y());
        setSelected(false);

        if (activate) {
            onPress.onPress(this);
        }
    }
}
