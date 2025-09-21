package ui.factorymethod.creator;

import ui.factorymethod.product.Button;

public abstract class Dialog {

    public void show() {
        Button ok = createButton();
        ok.render();
        ok.onClick(() -> System.out.println("OK clicked :" + ok));
    }

    protected abstract Button createButton();

}
