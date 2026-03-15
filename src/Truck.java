public class Truck extends LargeVehicle {
    private boolean heavyDuty;

    public Truck(String mk, String md, int y, String cr, boolean h, double p, int iq) {
        super(mk, md, y, p, cr, iq);
        heavyDuty = h;
    }

    public String toString() {
        String s = String.format("Truck: %d %s, %s, carries %s, price $%.2f each (%d in stock, %d sold)",
                getYear(), getMake(), getModel(), getCarries(), getPrice(), getInvQuantity(), getSoldQuantity());
        if (heavyDuty) {
            s = "Heavy-duty " + s;
        }
        return s;
    }
}
