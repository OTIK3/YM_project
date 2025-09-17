package nominals;

public abstract class Nominal {

    private Integer count = 0;
    private Integer nominal = 0;

    public Nominal(Integer count, Integer nominal) {
        this.count = count;
        this.nominal = nominal;
    }

    public Integer getCount() {
        return count;
    }

    public void reduceCount() {
        count--;
    }

    public Integer getNominal() {
        return nominal;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public abstract Nominal getCopyNominal();

}
