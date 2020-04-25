package controller.io;

import java.io.File;
import java.io.IOException;


public interface ScenarioLoader {

    /**
     * 
     * @param configurations
     * @return - optional of {@link ScenarioData}
     * @throws IOException
     */
    boolean load(File configurations) throws IOException;


}
