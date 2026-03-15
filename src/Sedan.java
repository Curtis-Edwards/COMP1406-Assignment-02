public class Sedan extends PassengerVehicle {
    public Sedan(String mk, String md, String c, int y, double p, int iq) {
        super(mk, md, c, y, p, iq);
    }

    public String toString() {
        return String.format("Sedan: %d %s, %s (%s), price $%.2f each (%d in stock, %d sold)",
                getYear(), getMake(), getModel(), getColor(), getPrice(), getInvQuantity(), getSoldQuantity());
    }
}
