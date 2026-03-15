public class Tire extends Item {
    private int wheelDiameter;
    private int sectionWidth;
    private double price;
    private boolean passengerTire;

    public Tire(int wd, int sw, boolean pt, double p, int iq) {
        super(p, iq);
        wheelDiameter = wd;
        sectionWidth = sw;
        passengerTire = pt;
    }

    public String toString() {
        String s = String.format("Tire with %d\" wheel diameter, %d mm section width, price $%.2f each (%d in stock, %d sold)",
                wheelDiameter, sectionWidth, getPrice(), getInvQuantity(), getSoldQuantity());
        if (passengerTire) {
            s = "Passenger " + s.substring(5);
        }
        return s;
    }
}
