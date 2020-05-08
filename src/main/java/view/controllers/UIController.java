package view.controllers;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import view.View;
import view.mediator.ControllerMediator;
import view.utils.ControllerVariablesNames;
import view.utils.ViewParameters;
import view.utils.observer.Observer;
import view.utils.observer.ViewSubject;

/**
 * The Controller of the main scene.
 * It is connected to a set of subControllers, responsible of handling different areas
 * of the GUI.
 * 
 * These are the {@link ControlPanelController}, the {@link SimTabController} and the
 * {@link MenuBarController}.
 * 
 * The communication among these classes is possible thanks to the {@link ControllerMediator}.
 * 
 * This class has a reference to the view, by which it is observed and to which sends updates
 * whenever a parameter in the GUI is changed.
 */
public class UIController implements Initializable, ViewSubject {

    @FXML
    private ControlPanelController settingsController;

    @FXML
    private MenuBarController menuController;

    @FXML
    private SimTabController simTabController;

    private ViewParameters viewParam = new ViewParameters(this);
    private View view;

    /**
     * @param location
     * @param resources
     * this method initialize this controller
    */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        this.menuController.setViewParam(viewParam);
        this.settingsController.setViewParam(viewParam);
        this.simTabController.setViewParam(viewParam);
        ControllerMediator.getInstance().registerMenuBarController(menuController);
        ControllerMediator.getInstance().registerControlPanelController(settingsController);
        ControllerMediator.getInstance().registerUIController(this);
    }

    public final void initUIController(final View view) {
        this.view = view;
        this.register(view);
    }

    /**
     * Tells the main scene that the simulation can begin and allows the user to set parameters.
     * This method is called by 
     */
    public final void createScenarioInstance() {
        view.loadScenario();
        settingsController.getControls().setDisable(false);
    }

    /**
     * Adds a new observer to the list of observers of this class.
     * @param obj
     */
    public final void register(final Observer obj) {
        Objects.requireNonNull(obj);
        this.observers.add(obj);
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

    /**
     * Tells the SimTab to render the current status of the simulation,
     * called by View.
     */
    public final void render() {
        // TODO
    }

    /**
     * Tells the SimTab to render the current status of the simulation,
     * called by View.
     */
    public final void render() {
        // TODO
    }

}
