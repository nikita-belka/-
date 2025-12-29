package model;

public abstract class Stone {
    private final String name;
    private final int weight;
    private final double price;
    private final double transparency;

    protected Stone(String name, int weight, double price, double transparency) {
        this.name = name;
        this.weight = weight;
        this.price = price;
        this.transparency = transparency;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public double getPrice() {
        return price;
    }

    public double getTransparency() {
        return transparency;
    }

    public abstract String getCategory();

    @Override
    public String toString() {
        return String.format("%s (%s) вес=%d карат цена=%.2f прозрачность=%.2f", name, getCategory(), weight, price, transparency);
    }
}
