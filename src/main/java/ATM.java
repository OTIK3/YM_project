import exceptions.CahceIsNotMultipleNominal;
import exceptions.NominalsIsEmpty;
import exceptions.NotMonetException;
import lombok.Getter;
import nominals.Nominal;
import nominals.NominalEnum;
import nominals.impl.NominalRub;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Банкомат.
 * Инициализируется набором купюр и умеет выдавать купюры для заданной суммы, либо отвечать отказом.
 * При выдаче купюры списываются с баланса банкомата.
 * Допустимые номиналы: 50₽, 100₽, 500₽, 1000₽, 5000₽.
 *
 * Другие валюты и номиналы должны легко добавляться разработчиками в будущем.
 * Многопоточные сценарии могут быть добавлены позже (например резервирование).
 *
 */
class ATM {

    @Getter
    private Integer allBalance = 0;

    @Getter
    private List<Nominal> nominals = new ArrayList<>();

    public ATM() {
        Random random = new Random();
        int countNominal = 100;

        // Распределяем количество купюр
        NominalEnum.RUB.getNominals()
                .forEach(n -> nominals.add(new NominalRub(random.nextInt(countNominal), n)));

        nominals.get(nominals.size() - 1).setCount(0);
        for (Nominal nominal : nominals) {
            allBalance += nominal.getCount() * nominal.getNominal();
        }
        System.out.println();
    }

    /**
     * Attempt to take money from ATM
     * @param cache amount to take
     * @return taken
     *
     * @apiNote Changed method name to correct typo
     */
    public synchronized Integer getCash(int cache) {
        // Добавлена проверка на отрицательность
        if (cache < 0) {
            throw new IllegalArgumentException("Invalid value to take from ATM. You can't take subzero value");
        }

        // Проверка на попытку снять больше чем есть в банкомате
        if (cache > allBalance) {
            throw new NotMonetException();
        }

        if (cache % 50 != 0) {
            throw new CahceIsNotMultipleNominal();
        }

        int index = 0;

        List<Nominal> nominalCopy = nominals.stream()
                .map(Nominal::getCopyNominal)
                .toList();
        while(cache > 0) {
            if (index >= nominalCopy.size()) {
                throw new NominalsIsEmpty();
            }
            cache = this.getCashAfterNominal(cache, nominalCopy.get(index));
            index++;
        }
        nominals = nominalCopy;
        return cache;
    }

    // Changed method name to correct typo
    private Integer getCashAfterNominal(Integer cache, Nominal nominal) {
        do {
            if (cache < nominal.getNominal()) {
                break;
            }
            if (nominal.getCount() == 0) {
                break;
            } else {
                nominal.reduceCount();
                cache -= nominal.getNominal();
            }
        }while(cache / nominal.getNominal() > 0);
        return cache;
    }

    /**
     * Return atm's nominal object by literal presentation of nominal
     * @param nominal literal presentation of nominal
     * @return atm's nominal object
     *
     *  @hidden replaced type to int because there was no reason to use Integer, also renamed method
     *  to be more read-friendly
     */
    public Nominal getInternalNominalByLiteral(int nominal) {
        return nominals.stream()
                .filter(n -> nominal == n.getNominal())
                .findFirst().orElse(null);
    }
    
}

