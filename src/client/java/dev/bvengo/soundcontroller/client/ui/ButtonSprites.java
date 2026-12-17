package dev.bvengo.soundcontroller.client.ui;

import java.util.Objects;
import net.minecraft.resources.Identifier;

public record ButtonSprites(Identifier off, Identifier on, Identifier offFocused, Identifier onFocused) {
    public ButtonSprites {
        Objects.requireNonNull(off, "off");
        Objects.requireNonNull(on, "on");
        Objects.requireNonNull(offFocused, "offFocused");
        Objects.requireNonNull(onFocused, "onFocused");
    }

    public static ButtonSprites forButton(Identifier button) {
        String path = button.getPath() + "_button_";
        String namespace = button.getNamespace();

        return new ButtonSprites(
                Identifier.fromNamespaceAndPath(namespace, path + "off"),
                Identifier.fromNamespaceAndPath(namespace, path + "on"),
                Identifier.fromNamespaceAndPath(namespace, path + "off_hovered"),
                Identifier.fromNamespaceAndPath(namespace, path + "on_hovered"));
    }

    public Identifier select(boolean selected, boolean focused) {
        if (selected) {
            return focused ? onFocused : on;
        }

        return focused ? offFocused : off;
    }
}
