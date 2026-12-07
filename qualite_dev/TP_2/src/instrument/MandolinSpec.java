package instrument;
import enumType.*;


public class MandolinSpec extends InstrumentSpec {
    public Style style;
    public MandolinSpec(Builder builder, String model, Type type, Wood backwood, Wood topwood,Style  pstyle) {
        super(builder,model,type,backwood,topwood);
        this.style=pstyle;

    }



    public Style getStyle()
    {
        return style;
    }
    @Override
    public boolean matches(InstrumentSpec otherspec){
        System.out.println("matches de mandolinrspec");
        if (otherspec instanceof MandolinSpec){
            return this.style== ((MandolinSpec) otherspec).getStyle() && super.matches(otherspec) ;
        }
        return false;
    }
}