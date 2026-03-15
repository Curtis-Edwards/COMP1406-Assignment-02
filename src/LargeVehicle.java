public abstract class LargeVehicle extends Vehicle {
    private String carries;

    public LargeVehicle(String mk, String md, int y, double p, String cr, int iq) {
        super(mk, md, y, p, iq);
        carries = cr;
    }

    // The get/set methods
    public String getCarries() { return carries; }
    public void setCarries(String newCarries) { carries = newCarries; }

}
