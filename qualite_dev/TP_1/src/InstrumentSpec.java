public class InstrumentSpec {
    private Builder builder ;
    private String model ;
    private Type type;
    private Wood backwWood,topWood;

    public InstrumentSpec(Builder parbuilder,String parmodel,Type partype,Wood parbackwWood,Wood partopWood){
        this.builder=parbuilder;
        this.model=parmodel;
        this.type=partype;
        this.backwWood=parbackwWood;
        this.topWood=partopWood;
    }

    public InstrumentSpec() {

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

    public Wood getbackwood(){
        return this.backwWood;
    }

    public Wood getTopWood() {
        return this.topWood;
    }
}
