import exceptions.CahceIsNotMultipleNominal;
import exceptions.NominalsIsEmpty;
import exceptions.NotMonetException;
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

    private Integer allBalance = 0;
    private List<Nominal> nominals = new ArrayList<>();

    public ATM() {
        Random random = new Random();
        int countNominal = 100;
        NominalEnum.RUB.getNominals()
                .forEach(n -> nominals.add(new NominalRub(random.nextInt(countNominal), n)));
        nominals.get(nominals.size() - 1).setCount(0);
        for (Nominal nominal : nominals) {
            allBalance += nominal.getCount() * nominal.getNominal();
        }
        System.out.println();
    }
    
    public Integer getCache(Integer cache) {
        //TODO проверить на отрицательность

        if (cache > allBalance) {
            throw new NotMonetException();
        }
        if (cache % 50 != 0) {
            throw new CahceIsNotMultipleNominal();
        }
        int cache2 = cache;
        int index = 0;

        List<Nominal> nominalCopy = nominals.stream()
                .map(Nominal::getCopyNominal)
                .toList();
        while(cache2 > 0) {
            if (index >= nominalCopy.size()) {
                throw new NominalsIsEmpty();
            }
            cache2 = this.getCacheAfterNominal(cache2, nominalCopy.get(index));
            index++;
        }
        nominals = nominalCopy;
        return cache;
    }

    private Integer getCacheAfterNominal(Integer cache, Nominal nominal) {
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

    public List<Nominal> getNominals() {
        return nominals;
    }

    public Integer getAllBalance() {
        return allBalance;
    }

    public Nominal getNominalByNominal(Integer nominal) {
        return nominals.stream()
                .filter(n -> nominal.equals(n.getNominal()))
                .findFirst().orElse(null);
    }
    
}

