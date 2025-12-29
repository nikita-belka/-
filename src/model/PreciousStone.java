package model;

public class PreciousStone extends Stone {
    private final String origin;

    public PreciousStone(String name, int weight, double price, double transparency, String origin) {
        super(name, weight, price, transparency);
        this.origin = origin;
    }

    public String getOrigin() {
        return origin;
    }

    @Override
    public String getCategory() {
        return "Драгоценный";
    }
}
