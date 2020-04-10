package controller;


public class DialogManager {

    private final DialogFactory dialogfactory = new DialogFactory();

    public final DialogFactory getDialogfactory() {
        return dialogfactory;
    }

}
