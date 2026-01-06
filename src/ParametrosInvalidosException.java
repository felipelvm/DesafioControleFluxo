public class ParametrosInvalidosException extends RuntimeException{
    /**
     * Construtor padrão sem mensagem detalhada.
     */
    public ParametrosInvalidosException() {
        super();
    }

    /**
     * Construtor com uma mensagem detalhada específica.
     * @param message A mensagem detalhada.
     */
    public ParametrosInvalidosException(String message) {
        super(message);
    }

    /**
     * Construtor com uma mensagem detalhada e a causa raiz (outra exceção).
     * @param message A mensagem detalhada.
     * @param cause A causa raiz.
     */
    public ParametrosInvalidosException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construtor com a causa raiz, mas sem mensagem detalhada.
     * @param cause A causa raiz.
     */
    public ParametrosInvalidosException(Throwable cause) {
        super(cause);
    }
}

