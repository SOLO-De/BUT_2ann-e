package instrument;
import enumType.*;

public abstract class InstrumentSpec {
    private Builder builder;
    private String model;
    private  Type type;
    private Wood Backwood, Topwood;
    public InstrumentSpec(Builder pbuilder,String pmodel,Type ptype,Wood bw,Wood tw){
        this.builder=pbuilder;
        this.model=pmodel;
        this.type=ptype;
        this.Backwood=bw;
        this.Topwood=tw;
    }

    public Type getType() {
        return type;
    }

    public Builder getBuilder() {
        return builder;
    }

    public Wood getBackwood() {
        return Backwood;
    }

    public Wood getTopwood() {
        return Topwood;
    }
    public String getModel(){
        return model;
    }

    public boolean matches(InstrumentSpec otherSpec){

        System.out.println("matches de instrrspec");
        return this.builder==otherSpec.getBuilder() &&
                this.model == otherSpec.getModel() &&
                this.type==otherSpec.getType() &&
                this.Backwood==otherSpec.getBackwood() &&
                this.Topwood==otherSpec.getTopwood();
    }

    public String toStrings(){
        return builder+"/n"++""
    }
}
