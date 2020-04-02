package controller.io;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.google.common.collect.RangeMap;

import model.ScenarioData;
 

public class ScenarioLoaderImpl implements ScenarioLoader {

    private final ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

    public final void load(final File configurations) throws IOException {
         try {
             ScenarioData scenario = mapper.readValue(configurations, ScenarioData.class);
             check();
       } catch (Exception e) {
             e.printStackTrace();
       }
   } 

   private void check() {
       RangeMap<Integer, String> limits = ModelLimits.getLimits();
   }
}
