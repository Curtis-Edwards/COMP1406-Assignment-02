public class SUV extends PassengerVehicle {
    private boolean allWheelDrive;

    public SUV(String mk, String md, String c, int y, boolean awd , double p, int iq) {
        super(mk, md, c, y, p, iq);
        allWheelDrive = awd;
    }

    public String toString() {
        String s = String.format("SUV: %d %s, %s (%s), price $%.2f each (%d in stock, %d sold)",
                getYear(), getMake(), getModel(), getColor(), getPrice(), getInvQuantity(), getSoldQuantity());
        if (allWheelDrive) {
            s = "AWD " + s;
        }
        return s;
    }
}
