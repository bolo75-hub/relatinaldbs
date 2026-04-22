package relationaldbs;

import org.slf4j.LoggerFactory;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
/**
 * 
 * @author mpeng
 * @author Manolo
 * Feb 4, 2026
 */
public class LoggingTest {
	int nostaticMember;
	// 1. Get the logger as usual, but cast it to the Logback implementation
	static Logger logger = (Logger) LoggerFactory.getLogger(LoggingTest.class);

	
	public static void main(String[] args) {
		logger.setLevel(Level.TRACE);
//		logger.setLevel(Level.DEBUG);
//		logger.setLevel(Level.INFO);
//		logger.setLevel(Level.WARN);
//		logger.setLevel(Level.ERROR);
        division(23, 0);
	}

	private static void division(int i, int j) {
		logger.trace("trace log: You have entered the method 'division'");
		logger.debug("debug log: we use this level of log to debug our program");
		logger.info("info log: this is used to show normal information that happens in our program");
		logger.warn("warn log: used to show potential problems but not vital");
		logger.error("error log: used for logging problems and errors that concern");
		try {
			int result = i / j;
			logger.trace("result = " + result);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
	}
	
}
