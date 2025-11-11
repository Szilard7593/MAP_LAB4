package Exceptii;

public class ExceptiiRepo extends RuntimeException {
    public ExceptiiRepo(String message) {
        super(message);
    }

}