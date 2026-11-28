package instrument;
import enumType.*;
import java.util.Map;

public  class InstrumentSpec {
    private Map<Specification,Object> Specs;
    public InstrumentSpec(Map<Specification,Object> pSpec){
        this.Specs=pSpec;
    }


    public boolean matches(InstrumentSpec otherSpec) {
        for(Specification keys :otherSpec.Specs.keySet()){
            if(!this.Specs.containsKey(keys)){
                return false;
            }
            if(!this.Specs.get(keys).equals(otherSpec.Specs.get(keys))){
                return false;
            }

        }
        return true;
    }
}
