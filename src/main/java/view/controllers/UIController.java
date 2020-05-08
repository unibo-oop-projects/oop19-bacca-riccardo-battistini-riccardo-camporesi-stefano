package view.controllers;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;

import controller.Controller;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import view.View;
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

    private Controller controller;
    private View view;

    private List<Observer> observers;

    /**
     * @param location
     * @param resources
     * this method initialize this controller
    */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        menuController.setViewParam(viewParam);
        controlController.setViewParam(viewParam);
        simTabController.setViewParam(viewParam);
        ControllerMediator.getInstance().registerMenuBarController(menuController);
        ControllerMediator.getInstance().registerControlPanelController(controlController);
        ControllerMediator.getInstance().registerUIController(this);
        observers = new LinkedList<>();
    }

    public final void initUIController(final Controller controller, final View view) {
        this.controller = controller;
        this.view = view;
    }

    /**
     * 
     */
    public final void createScenarioInstance() {
        controller.loadSimulation();
        controlController.getControls().setDisable(false);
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









