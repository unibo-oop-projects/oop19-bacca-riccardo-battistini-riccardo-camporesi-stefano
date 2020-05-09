package utils;

import javax.annotation.concurrent.ThreadSafe;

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
@ThreadSafe
public final class Log {

    private static class LazyLogsHolder {

        private static final Logger LOGTOCONSOLE = 
                LoggerFactory.getLogger(Log.class);
        private static Logger getConsoleLogger() {
            return LOGTOCONSOLE;
        }
       
    }

    private Log() { };

    /**
     * @return a logger which outputs on STDIN
     */
    public static Logger getConsoleLogger() {
        return LazyLogsHolder.getConsoleLogger();
    }

}
