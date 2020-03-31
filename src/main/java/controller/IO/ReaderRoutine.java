package controller.IO;

import java.io.File;
import java.io.IOException;

/**
 * Set the rules a file must respect to be recognised as a scenario.
 * 
 * It is typically called by the class {@link Scenario} during the SETUP phase to
 * initialize variables and components used for running the simulation.
 * 
 * It states what variables can be read from the file and in which order.
 * 
 * Throws an IO exception if the file is not compliant with the conventions adopted.
 * 
 * The values read then should be taken through getters by the scenario
 */
public interface ReaderRoutine {

        /**
         * Following its conventions the reader assign each value read in the
         * configuration's file to the corresponding variable, this method must
         * be called before accessing the fields of the reader through its getters.
         * 
         * @param configurations
         */
        void read(File configurations) throws IOException;

}
