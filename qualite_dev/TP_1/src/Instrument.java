public abstract class Instrument {
    private String serialNumber;
    private double price;
    private InstrumentSpec InstruSpec;
    public Instrument(String parNumber,double parprice,InstrumentSpec parInstSpec){
        this.serialNumber=parNumber;
        this.price=parprice;
        this.InstruSpec=parInstSpec;
    }

    public Instrument() {

    }


    public String getSerialNumber(){
        return this.serialNumber;
    }
    public double getPrice(){
        return this.price;
    }
    public void setPrice(double parprice){
        this.price=parprice;
    }
    public InstrumentSpec getSpec(){
        return this.InstruSpec;
    }
}
