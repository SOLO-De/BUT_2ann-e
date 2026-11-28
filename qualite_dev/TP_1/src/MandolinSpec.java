public class MandolinSpec extends InstrumentSpec{
    private Builder builder ;
    private String model ;
    private Type type;
    public int numberStrings;
    private Wood backwWood,topWood;
    public MandolinSpec(Builder parbuilder, String parmodel, Type partype, Wood parbackwWood, Wood partopWood, int parStrings) {
        super();
        this.builder=parbuilder;
        this.model=parmodel;
        this.type=partype;
        this.backwWood=parbackwWood;
        this.numberStrings=parStrings;
        this.topWood=partopWood;
    }

    public Builder getBuilder() {
        return this.builder;
    }

    public String getModel() {
        return this.model;
    }

    public Type getType() {
        return this.type;
    }

    public int getNumberStrings() {
        return numberStrings;
    }

    public Wood getbackwood(){
        return this.backwWood;
    }

    public Wood getTopWood() {
        return this.topWood;
    }
}
