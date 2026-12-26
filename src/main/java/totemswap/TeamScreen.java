package totemswap;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.Locale;

public class TeamScreen extends Screen {
    public TeamScreen() {
        super(Text.literal("Тиммейты"));
    }

    @Override
    protected void init() {
        TextFieldWidget field = new TextFieldWidget(textRenderer,
                width / 2 - 100, height / 2 - 24, 200, 20, Text.literal("Ник"));
        field.setMaxLength(16);
        addDrawableChild(field);
        setInitialFocus(field);

        addDrawableChild(ButtonWidget.builder(Text.literal("Добавить / убрать"), b -> {
            String nick = field.getText().trim().toLowerCase(Locale.ROOT);
            if (nick.isEmpty()) return;
            boolean added = Teammates.NICKS.add(nick);
            if (!added) Teammates.NICKS.remove(nick);
            if (client.player != null) {
                client.player.sendMessage(Text.literal((added ? "Добавил " : "Убрал ") + nick), true);
            }
            close();
        }).dimensions(width / 2 - 100, height / 2 + 4, 200, 20).build());
    }
}
