package fontys.sem3.fanzone.exceptions;

public class ItemAlreadyInCart extends RuntimeException {
    public ItemAlreadyInCart(String message) {
        super(message);
    }
}
