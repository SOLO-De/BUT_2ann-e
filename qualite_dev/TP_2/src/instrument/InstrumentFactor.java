package instrument;

public class InstrumentFactor {
    public static Instrument createInstrument(String serialNumber , double price,InstrumentSpec instrumentspec ){
        if(instrumentspec instanceof GuitarSpec){
            return new Guitar(serialNumber,price,(GuitarSpec) instrumentspec);
        }
        if(instrumentspec instanceof MandolinSpec){
            return new Mandolin(serialNumber,price,(MandolinSpec) instrumentspec);
        }
        return null;
    }
}
