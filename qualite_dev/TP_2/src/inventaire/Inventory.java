package inventaire;

import instrument.*;


import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Inventory {
    private List instruments;
    public Inventory(){
        instruments = new LinkedList();
    }
    public void addInstrument(String number, double price, InstrumentSpec instSpec){
            instruments.add(  InstrumentFactor.createInstrument(number ,price,instSpec));
    }

    public Instrument getInstrument(String serialNumber) {
        for (Iterator i = instruments.iterator(); i.hasNext();){
            Instrument instrument= (Instrument) i.next();
            if(instrument.getSerialNumber().equals(serialNumber)){
                return instrument;
            }
        }
        return null;
    }

    public List search(InstrumentSpec searchinstrument) {
        List matchingInst= new LinkedList();
        for (Iterator i = instruments.iterator(); i.hasNext();){
            Instrument instrument =(Instrument)i.next();
            if (searchinstrument.matches(instrument.getSpec())){
                matchingInst.add(instrument);
            }
        }
        return matchingInst;
    }
}