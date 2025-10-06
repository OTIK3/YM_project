package nominals;

import lombok.AllArgsConstructor;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
public abstract class Nominal {

    @Getter
    @Setter
    private Integer count = 0;

    @Getter
    private Integer nominal = 0;

    public void reduceCount() {
        count--;
    }

    public abstract Nominal getCopyNominal();
}
