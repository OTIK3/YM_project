package exceptions;

public class NominalsIsEmpty extends RuntimeException {
    public NominalsIsEmpty() {
        super("Нужное количество номинала не достаточно!");
    }
}
