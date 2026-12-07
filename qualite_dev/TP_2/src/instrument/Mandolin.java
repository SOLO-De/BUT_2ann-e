package instrument;

public class Mandolin extends Instrument {
    private String serialNumber;
    private double price;
    private MandolinSpec mandolinspec;
    public Mandolin(String parNumber, double parprice,  MandolinSpec parMandolinSpec) {
        super(parNumber,parprice,parMandolinSpec);

    }

    @Override
    public String getSerialNumber() {
        return serialNumber;
    }


    public double getPrice() {
        return price;
    }

    public void setPrice(double parprice){
        this.price=parprice;
    }

    public MandolinSpec getMandolinspec() {
        return mandolinspec;
    }
}
