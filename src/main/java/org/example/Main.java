package org.example;

import org.example.config.AppConfig;
import org.example.view.SwingView;
import org.example.view.View;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        AppConfig config = AppConfig.getInstance();

        View view = createView(config.getViewType());

        view.showMessage("PRUEBA");
    }

    private static View createView(String type) {
        return switch (type.toLowerCase()) {
            case "swing" -> new SwingView();
            default       -> null;
        };
    }
}
