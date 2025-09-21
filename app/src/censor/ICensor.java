package censor;

public interface ICensor {
	/**
	 * Censors a given message.
	 * @param message the message to censor
	 * @return the censored message
	 */
	public String censorMessage(String message);
}
