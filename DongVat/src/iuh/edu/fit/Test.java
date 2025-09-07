package iuh.edu.fit;

public class Test {
    public static void main(String[] args) {
        
        cat cat = new cat(Gender.FEMALE, 2, FurColor.PATTERN);
        System.out.println("Cat: " + cat.getGender() + ", " + cat.getAge() + " years old, Fur: " + cat.getFurColor());
        System.out.println("Sound: " + cat.makeSound());
        System.out.println("Move: " + cat.move());
        System.out.println("Is mammal? " + cat.isMammal());

        System.out.println("------");

        Fish fish = new Fish(Gender.MALE, 1, HabitedWater.SALTWATER);
        System.out.println("Fish: " + fish.getGender() + ", " + fish.getAge() + " years old, Lives in: " + fish.getHabitedWater());
        System.out.println("Sound: " + fish.makeSound());
        System.out.println("Move: " + fish.move());
        System.out.println("Is mammal? " + fish.isMammal());
    }
}
