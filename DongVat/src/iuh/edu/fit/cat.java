package iuh.edu.fit;

public class cat extends Animal {
    private FurColor furColor;

    // Constructors
    public cat() {}

    public cat(Gender gender, int age, FurColor furColor) {
        super(gender, age);
        this.furColor = furColor;
    }

    // Getter
    public FurColor getFurColor() {
        return furColor;
    }

    // Implement abstract methods
    @Override
    public String makeSound() {
        return "Meow";
    }

    @Override
    public String move() {
        return "Cat walks gracefully";
    }

    @Override
    public boolean isMammal() {
        return true;
    }
}
