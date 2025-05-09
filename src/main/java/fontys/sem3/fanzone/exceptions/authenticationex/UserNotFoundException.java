package fontys.sem3.fanzone.exceptions.authenticationex;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
}
