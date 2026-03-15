public abstract class Item {
    private double price;
    private int invQuantity;
    private int soldQuantity;

    public Item(double p, int iq) {
        price = p;
        invQuantity = iq;
        soldQuantity = 0;
    }

    // The get/set methods
    public double getPrice() { return price; }
    public void setPrice(double newPrice) { price = newPrice; }
    public int getInvQuantity() { return invQuantity; }
    public void setInvQuantity(int newInvQuantity) { invQuantity = newInvQuantity; }
    public int getSoldQuantity() { return soldQuantity; }

    public double sellUnits(int amount) {
        if (invQuantity >= amount) {
            invQuantity -= amount;
            soldQuantity += amount;
            return (amount * price);
        } else {
            return 0.0;
        }
    }
}
