public class Minivan extends LargeVehicle {
    private boolean covered;

    public Minivan(String mk, String md, int y, String cr, boolean cv, double p, int iq) {
        super(mk, md, y, p, cr, iq);
        covered = cv;
    }

    public String toString() {
        String s = String.format("Minivan: %d %s, %s, carries %s, price $%.2f each (%d in stock, %d sold)",
                getYear(), getMake(), getModel(), getCarries(), getPrice(), getInvQuantity(), getSoldQuantity());
        if (covered) {
            s = "Covered " + s;
        }
        return s;
    }
}
