package sorting;

public class Error extends RuntimeException {
    public Error(String message) {
        super(message);
        System.exit(0);
    }
}
