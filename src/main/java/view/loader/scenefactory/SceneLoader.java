package view.loader.scenefactory;

import java.io.IOException;

/**
 * This is an interface for Dialogs. These objects can be shown as popups and interact with the user.
 */
public interface SceneLoader {

    /**
     * Sets and show the dialog.
     */
    void load() throws IOException;
}

