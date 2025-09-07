package iuh.edu.fit;

public class Fish extends Animal {
    private HabitedWater habitedWater;

    
    public Fish() {}

    public Fish(Gender gender, int age, HabitedWater habitedWater) {
        super(gender, age);
        this.habitedWater = habitedWater;
    }

    
    public HabitedWater getHabitedWater() {
        return habitedWater;
    }

    
    public void setHabitedWater(HabitedWater habitedWater) {
        this.habitedWater = habitedWater;
    }

    
    @Override
    public String makeSound() {
        return "Blub blub";
    }

    @Override
    public String move() {
        return "Fish swims in water";
    }

    @Override
    public boolean isMammal() {
        return false;
    }
}
