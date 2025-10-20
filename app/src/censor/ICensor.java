package censor;

import java.io.FileNotFoundException;

/**
 * Interface defining the contract for message censorship functionality.
 * All censor implementations must provide a method to censor input messages
 * according to their specific filtering strategies.
 *
 * @author Censor Module Team
 * @version 1.0
 */
public interface ICensor {
	/**
	 * Censors a given message according to the implementation's specific strategy.
	 * This method processes the input string to detect and handle inappropriate content,
	 * returning a modified version that complies with content guidelines.
	 *
	 * @param message the original text message to be processed and censored
	 * @return a censored version of the input message with inappropriate content filtered
	 */
	public String censorMessage(String message);
}
