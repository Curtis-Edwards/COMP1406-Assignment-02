public abstract class Vehicle extends Item {
    private String make;
    private String model;
    private int year;

    public Vehicle(String mk, String md, int y, double p, int iq) {
        super(p, iq);
        make = mk;
        model = md;
        year = y;
    }

    // The get/set methods
    public String getMake() { return make; }
    public void setMake(String newMake) { make = newMake; }
    public String getModel() { return model; }
    public void setModel(String newModel) { model = newModel; }
    public int getYear() { return year; }
    public void setYear(int newYear) { year = newYear; }
}
