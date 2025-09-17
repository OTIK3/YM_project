package exceptions;

public class CahceIsNotMultipleNominal extends RuntimeException {
    public CahceIsNotMultipleNominal() {
        super("Деньги не могут быть выданы, проверьте кратность!");
    }
}
