package exceptions;

public class NotMonetException extends RuntimeException {
    public NotMonetException() {
        super("В банкомате нет столько денег!");
    }
}
