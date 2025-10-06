import exceptions.NominalsIsEmpty;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ATMTest {

    @Test
    public void successGetCache() {
        ATM atm = new ATM();
        Integer countBefore = atm.getInternalNominalByLiteral(1000).getCount();
        atm.getCash(2000);
        Integer countAfter = atm.getInternalNominalByLiteral(1000).getCount();
        Assertions.assertEquals(countAfter + 2, countBefore);
    }

    @Test
    public void emptyNominal() {
        ATM atm = new ATM();
        Integer countBefore = atm.getInternalNominalByLiteral(100).getCount();
        Assertions.assertThrows(NominalsIsEmpty.class, () -> atm.getCash(150));
        atm.getCash(100);
        atm.getCash(100);
        Integer countAfter = atm.getInternalNominalByLiteral(100).getCount();
        Assertions.assertEquals(countAfter + 2, countBefore);
    }

}
