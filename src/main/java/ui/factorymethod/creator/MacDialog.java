package ui.factorymethod.creator;

import ui.factorymethod.product.Button;
import ui.factorymethod.product.MacButton;

public class MacDialog extends Dialog {
    @Override protected Button createButton() {
        return new MacButton();
    }
}
