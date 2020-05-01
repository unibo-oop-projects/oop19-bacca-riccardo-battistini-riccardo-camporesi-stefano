package controller.io.loader;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import controller.io.data.ScenarioData;
import view.utils.dialog.DialogManager;

public class ScenarioLoaderImpl implements ScenarioLoader {

    private static final Logger LOGGER = LoggerFactory.getLogger(ScenarioLoader.class);
    private final ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
    private Optional<ScenarioData> scenario;
    private static final DialogManager MANAGER = new DialogManager();

    @Override
    public final boolean load(final File configurations) throws IOException {
         try {
             scenario = Optional.of(mapper.readValue(configurations, ScenarioData.class));

       } catch (Exception e) {
             MANAGER.getDialogfactory().fileContentNotRecognized(e).show();
             LOGGER.error("Unable to read file from input");
       }
        return scenario == null;
   } 
}
