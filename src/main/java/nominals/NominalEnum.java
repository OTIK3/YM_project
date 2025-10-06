package nominals;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public enum NominalEnum {

    RUB(List.of(5000, 1000, 500, 100, 50));

    private final List<Integer> nominals;
}
