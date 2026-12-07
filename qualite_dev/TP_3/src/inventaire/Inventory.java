package inventaire;

import instrument.*;


import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Inventory {
    private List<Instrument> Instruments;
    public Inventory(){
        Instruments = new LinkedList<Instrument>();
    }
    public void addInstrument(String Number, double price, InstrumentSpec InstSpec){
        Instruments.add(new Instrument(Number,price, InstSpec) );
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