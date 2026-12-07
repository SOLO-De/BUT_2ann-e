package instrument;

public class Guitar extends Instrument {
    private String serialNumber;
    private double price;
    private GuitarSpec GuitarSpec;
    public Guitar(String parNumber, double parprice,  GuitarSpec parGuitarSpec) {
        super(parNumber,parprice,parGuitarSpec);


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

    /*public GuitarSpec getGuitarSpec() {
        return GuitarSpec;
    }*/

}
