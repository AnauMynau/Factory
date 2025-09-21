package ui.factorymethod.creator;

import ui.factorymethod.product.Button;
import ui.factorymethod.product.WinButton;

public class WinDialog extends Dialog {
    @Override protected Button createButton() {
        return new WinButton();
    }
}
