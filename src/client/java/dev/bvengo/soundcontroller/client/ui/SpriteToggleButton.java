package dev.bvengo.soundcontroller.client.ui;

import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class SpriteToggleButton extends SpriteButton {
    private final Consumer<Boolean> onChange;

    public SpriteToggleButton(int x, int y, int width, int height, Component label,
            ButtonSprites sprites, boolean selected, Consumer<Boolean> onChange) {
        super(x, y, width, height, label, sprites, button -> {});

        setSelected(selected);
        this.onChange = Objects.requireNonNull(onChange, "onChange");
    }

    @Override
    public void onPress(InputWithModifiers input) {
        setSelected(!isSelected());
        onChange.accept(isSelected());
    }

    @Override
    protected MutableComponent createNarrationMessage() {
        return Component.translatable("soundcontroller.button.toggle", getMessage(),
                Component.translatable(isSelected() ? "options.on" : "options.off"));
    }
}
