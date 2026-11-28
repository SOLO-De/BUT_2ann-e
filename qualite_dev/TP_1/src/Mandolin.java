public class Mandolin extends Instrument{
    private String serialNumber;
    private double price;
    private MandolinSpec Mandolinspec;
    public Mandolin(String parNumber, double parprice,  MandolinSpec parMAndolinSpec) {
        super();
        this.serialNumber=parNumber;
        this.price=parprice;
        this.Mandolinspec=parMAndolinSpec;


    }

    @Override
    public String getSerialNumber() {
        return serialNumber;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public void setPrice(double parprice){
        this.price=parprice;
    }

    public MandolinSpec getMandolinspec() {
        return Mandolinspec;
    }
}
