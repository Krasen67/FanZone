package fontys.sem3.fanzone.exceptions.authenticationex;

public class PasswordsNotMatching extends RuntimeException {
    public PasswordsNotMatching(String message) {
        super(message);
    }
}
