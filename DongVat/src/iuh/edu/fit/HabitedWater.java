package iuh.edu.fit;

public enum HabitedWater {
    SALTWATER("Saltwater"),
    FRESHWATER("Freshwater"),
    BRACKISHWATER("Brackishwater");

    private String water;

    
    HabitedWater(String water) {
        this.water = water;
    }

   
    @Override
    public String toString() {
        return water;
    }
}
