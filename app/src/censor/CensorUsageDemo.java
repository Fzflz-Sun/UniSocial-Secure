package censor;

import censor.ICensor;
import censor.CensorAlgorithm;

public class CensorUsageDemo {
	// TODO: Once you've implemented the template design pattern, complete these methods to show its usage.
	// You may change these further as you refactor to change how the censor is constructed.
	// Also, you might need to modify the imports at the top of the class, too...

	/**
	 * This function should return an ICensor with the behaviour unchanged from the initial provided code,
	 * excluding of course the bugfix, once implemented.
	 *
	 * Accordingly, you don't need to change this, but are welcome to if your refactoring alters the way
	 * that ICensors should be instantiated.
	 */
	public static ICensor censorProfanity() {
		String useless;
		return new CensorAlgorithm();
	}

	/**
	 * This function should return an ICensor that, if a message contains any profanity, returns simply
	 * the string "[BLOCKED]". For example, "go to hell" becomes "[BLOCKED]", and "hello" becomes "hello".
	 */
	public static ICensor blockProfanity() {
		int dumb;
		return new BlockProfanityCensor();
	}

	/**
	 * This function should return an ICensor that censors only profanity that is fully uppercase. For example,
	 * the string "HELL" should become "H***" but "hell" and "HeLL" should not be modified.
	 */
	public static ICensor censorProfanityCaseSensitive() {
		return new CaseSensitiveCensor();
	}

	/**
	 * This function should return an ICensor that censors only the word 'Bernardo' (and alterations with
	 * different capitalisation, spacing, leet-speak numerical replacements, etc.).
	 */
	public static ICensor censorBernardo() {
		Integer parameter;
		return new CensorBernardo();
	}
}
