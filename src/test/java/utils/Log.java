package utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Thread-safe log class with lazy initialisation as seen in the course.
 * The chosen logger is Apache log4j with slf4j as bridge.
 * This log supports the use of a configuration file.
 * 
 * With the default configuration users could chose to log only on the Console
 * or also on a file "debug.log", located in the folder "logs", at the root of the project.
 */
public final class Log {

    private static class LazyLogsHolder {

        private static boolean configured = false;

        private static final String LOGCONFIGURL = 
                "configurations/log4j2.yaml";

        private static final Logger LOGTOCONSOLE = 
                LoggerFactory.getLogger("Root");

        private static final Logger APPENDTOFILE = 
                LoggerFactory.getLogger("logToFile");

        /**
         * The first time a logger is used is set the system
         * property that tells log4j where to find its configuration file.
         */
        private static void setConfiguration() {
            configured = true;
            System.setProperty("log4j.configurationFile", 
                    ClassLoader.getSystemResource(LOGCONFIGURL)
                               .getPath());
        }

        private static Logger getConfiguredConsoleLogger() {
            if (!configured) {
                setConfiguration();
            }
            return LOGTOCONSOLE;
        }

        private static Logger getConfiguredAppendToFileLogger() {
            if (!configured) {
                setConfiguration();
            }
            return APPENDTOFILE;
        }
    }

    private Log() { };

    /**
     * @return a logger which outputs on STDIN
     */
    public static Logger getConsoleLogger() {
        return LazyLogsHolder.getConfiguredConsoleLogger();
    }

    /**
     * @return a logger which outputs both on STDIN and on a log file. 
     */
    public static Logger getLogger() {
        return LazyLogsHolder.getConfiguredAppendToFileLogger();
    }

}
