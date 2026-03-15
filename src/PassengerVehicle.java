public abstract class PassengerVehicle extends Vehicle {
    private String color;

    public PassengerVehicle(String mk, String md, String c, int y, double p, int iq) {
        super(mk, md, y, p, iq);
        color = c;
    }

    // The get/set methods
    public String getColor() { return color; }
    public void setColor(String newColor) { color = newColor; }
}
