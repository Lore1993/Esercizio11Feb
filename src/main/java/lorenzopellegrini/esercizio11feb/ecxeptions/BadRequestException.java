package lorenzopellegrini.esercizio11feb.ecxeptions;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}