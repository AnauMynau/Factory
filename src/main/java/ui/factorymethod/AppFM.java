package ui.factorymethod;

import ui.factorymethod.creator.Dialog;
import ui.factorymethod.creator.MacDialog;
import ui.factorymethod.creator.WinDialog;

public class AppFM {
    public static void main(String[] args) {

        // Select a specific "creator" (no switch by platforms in the business code)

        runDemo(new WinDialog());
        runDemo(new MacDialog());
    }

    private static void runDemo(Dialog dialog) {
        System.out.println("== " + dialog.getClass().getSimpleName() + " ==");
        dialog.show();
        System.out.println();
    }
}
