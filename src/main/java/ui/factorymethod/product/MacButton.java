package ui.factorymethod.product;

public class MacButton implements Button {
    private Runnable onClick = () -> {};

    @Override public void render() {
        System.out.println("[Mac] Render Button");
    }

    @Override public void onClick(Runnable action) {
        if (action != null) this.onClick = action;
        this.onClick.run();
    }

    @Override public String toString() { return "MacButton"; }
}
