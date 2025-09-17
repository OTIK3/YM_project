import exceptions.NominalsIsEmpty;
import nominals.Nominal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ATMTest {

    @Test
    public void successGetCache() {
        ATM atm = new ATM();
        Nominal nominal = atm.getNominalByNominal(1000);
        Integer countBefore = nominal.getCount();
        atm.getCache(2000);
        Integer countAfter = nominal.getCount();
        Assertions.assertEquals(countAfter + 2, countBefore);
    }

    @Test
    public void emptyNominal() {
        ATM atm = new ATM();
        Integer countBefore = atm.getNominalByNominal(100).getCount();
        Assertions.assertThrows(NominalsIsEmpty.class, () -> atm.getCache(150));
        atm.getCache(100);
        atm.getCache(100);
        Integer countAfter = atm.getNominalByNominal(100).getCount();
        Assertions.assertEquals(countAfter + 2, countBefore);
    }

}
