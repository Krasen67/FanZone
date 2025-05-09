package fontys.sem3.fanzone.exceptions.authenticationex;

public class UserWithThisUsernameAlreadyExists extends RuntimeException {
    public UserWithThisUsernameAlreadyExists(String message) {
        super(message);
    }
}
