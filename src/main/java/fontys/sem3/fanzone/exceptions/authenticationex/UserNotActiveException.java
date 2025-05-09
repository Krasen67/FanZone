package fontys.sem3.fanzone.exceptions.authenticationex;

public class UserNotActiveException extends RuntimeException {
    public UserNotActiveException(String message) {
        super(message);
    }
}
