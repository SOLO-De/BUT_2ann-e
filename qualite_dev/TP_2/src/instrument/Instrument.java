package instrument;

public abstract class  Instrument {
    private String serialNumber;
    private double price;
    private InstrumentSpec instrumentSpec;
    public Instrument(String serialnumber,double price,InstrumentSpec instSpec){
        this.serialNumber =serialnumber;
        this.price=price;
        this.instrumentSpec=instSpec;
    }
    public String getSerialNumber() {
        return serialNumber;
    }
    public double Getprice(){
        return price ;
    }
    public void setPrice(double prix){
        this.price=prix;
    }
    public InstrumentSpec getSpec(){
        return instrumentSpec;
    }
}
