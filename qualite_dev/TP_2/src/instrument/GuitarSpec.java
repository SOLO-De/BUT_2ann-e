package instrument;
import enumType.*;


public class GuitarSpec extends InstrumentSpec {

    public int numberStrings;
    public GuitarSpec(Builder builder, String model, Type type, Wood backwood, Wood topWood, int Strings) {
        super (builder,model,type,backwood,topWood);
        this.numberStrings=Strings;
    }



    public int getNumberStrings() {
        return numberStrings;
    }

    @Override
    public boolean matches(InstrumentSpec otherspec){
        System.out.println("matches de guitarspec");
        if (otherspec instanceof GuitarSpec){
            return this.numberStrings== ((GuitarSpec) otherspec).getNumberStrings() && super.matches(otherspec) ;
        }
        return false;
    }
}