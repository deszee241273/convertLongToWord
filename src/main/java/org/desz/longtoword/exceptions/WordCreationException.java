/**
 *
 */
package org.desz.longtoword.exceptions;

/**
 *
 */
public class WordCreationException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/**
	 *
	 */
	public WordCreationException() {
	}

	/**
	 * @param message
	 */
	public WordCreationException(String message) {
		super(message);

	}

	/**
	 * @param cause
	 */
	public WordCreationException(Throwable cause) {
		super(cause);

	}

	/**
	 * @param message
	 * @param cause
	 */
	public WordCreationException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * @param message
	 * @param cause
	 * @param enableSuppression
	 * @param writableStackTrace
	 */
	public WordCreationException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);

	}

}
