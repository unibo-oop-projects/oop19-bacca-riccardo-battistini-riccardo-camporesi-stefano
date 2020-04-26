package controller.io.loader;

import java.io.File;
import java.io.IOException;

import controller.io.data.ScenarioData;


public interface ScenarioLoader {

    /**
     * 
     * @param configurations
     * @return - optional of {@link ScenarioData}
     * @throws IOException
     */
    boolean load(File configurations) throws IOException;


}
