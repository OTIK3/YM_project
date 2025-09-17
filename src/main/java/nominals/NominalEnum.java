package nominals;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public enum NominalEnum {

    RUB(List.of(50, 100, 500, 1000, 5000))
    ;

    private final List<Integer> nominals;

    NominalEnum(List<Integer> nominals) {
        this.nominals = nominals.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
    }

    public List<Integer> getNominals() {
        return nominals;
    }
}
