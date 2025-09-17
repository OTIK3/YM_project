package nominals.impl;

import nominals.Nominal;

public class NominalRub extends Nominal {

    public NominalRub(Integer count, Integer nominal) {
        super(count, nominal);
    }

    @Override
    public Nominal getCopyNominal() {
        return new NominalRub(this.getCount(), this.getNominal());
    }

}
