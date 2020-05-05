package view.controllers;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import view.mediator.ControllerMediator;
import view.utils.ControllerVariablesNames;
import view.utils.ViewParameters;
import view.utils.observer.Observer;
import view.utils.observer.ViewSubject;

/**
 * The Controller related to the base.fxml GUI.
 */
public class UIController implements Initializable, ViewSubject {

    private ViewParameters viewParam = new ViewParameters(this);

    @FXML
    private ControlPanelController controlController;

    @FXML
    private MenuBarController menuController;

    @FXML
    private SimTabController simTabController;

    private List<Observer> observers;

    /**
     * @param location
     * @param resources
     * this method initialize this controller
    */
    public final void initialize(final URL location, final ResourceBundle resources) {
        menuController.setViewParam(viewParam);
        controlController.setViewParam(viewParam);
        simTabController.setViewParam(viewParam);
        ControllerMediator.getInstance().registerMenuBarController(menuController);
        ControllerMediator.getInstance().registerControlPanelController(controlController);
        ControllerMediator.getInstance().registerUIController(this);
        observers = new LinkedList<>();
    }


    public final void createScenarioInstance() {
        controlController.getControls().setDisable(false);
        //ci sarà l'istanza di controller
        //avviso controller tramite quell'istanza di creare basic scenario tramite questo metodo
    }


    /**
     * @param obj
     * new observer to register
     */
    public final void register(final Observer obj) {
        this.observers.add(Optional.of(obj).orElseThrow());
    }

    /**
     * @param obj
     */
    public final void unregister(final Observer obj) {
        observers.remove(obj);
    }

    /**
     * this method notify observers to update.
     */
    public final void notifyObservers() {
        this.observers.forEach(x -> x.update());
    }


    /**
     * @return values instance
     * @param obj
     */
    public final Map<ControllerVariablesNames, Double> getUpdate(final Observer obj) {
        return viewParam.getValues();
    }
}









