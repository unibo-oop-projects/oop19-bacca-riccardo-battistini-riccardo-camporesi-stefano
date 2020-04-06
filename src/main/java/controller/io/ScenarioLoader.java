package controller.io;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

public interface ScenarioLoader {

    /**
     * 
     * @param configurations
     * @return - optional of {@link ScenarioData}
     * @throws IOException
     */
    Optional<ScenarioData> load(File configurations) throws IOException;

}
