package inventaire;

import instrument.*;


import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Inventory {
    private List Instruments;
    public Inventory(){
        Instruments = new LinkedList();
    }
    public void addInstrument(String Number, double price, InstrumentSpec InstSpec){
        if (InstSpec  instanceof GuitarSpec) {
            Instruments.add(new Guitar(Number, price,(GuitarSpec)  InstSpec));
        } else
            Instruments.add(new Mandolin(Number, price, (MandolinSpec) InstSpec));

    }

    public Instrument getInstrument(String serialNumber) {
        for (Iterator i = Instruments.iterator();i.hasNext();){
            Instrument instrument= (Instrument) i.next();
            if(instrument.getSerialNumber().equals(serialNumber)){
                return instrument;
            }
        }
        return null;
    }

    public List search(InstrumentSpec searchinstrument) {
        List matchingInst= new LinkedList();
        for (Iterator i = Instruments.iterator(); i.hasNext();){
            Instrument instrument =(Instrument)i.next();
            if (searchinstrument.matches(instrument.getSpec())){
                matchingInst.add(instrument);
            }
        }
        return Instruments;
    }
}