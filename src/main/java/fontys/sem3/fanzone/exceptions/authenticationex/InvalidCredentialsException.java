package fontys.sem3.fanzone.exceptions.authenticationex;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}
