package iuh.edu.fit;

public enum FurColor {
    SOLID("Solid"),
    PATTERN("Pattern");

    private String meaning;

    FurColor(String meaning) {
        this.meaning = meaning;
    }

    @Override
    public String toString() {
        return meaning;
    }
}
