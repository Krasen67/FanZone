package fontys.sem3.fanzone.exceptions.authenticationex;

public class WrongPassword extends RuntimeException {
    public WrongPassword(String message) {
        super(message);
    }
}
