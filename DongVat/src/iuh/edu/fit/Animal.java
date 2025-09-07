package iuh.edu.fit;



public abstract class Animal {
	protected Gender gender;
    protected int age;

    public Animal() {}

    public Animal(Gender gender, int age) {
        this.gender = gender;
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public int getAge() {
    	
    
        return age;
    }

   
    public void setGender(Gender gender) {
    	if(gender == null) {
    		throw new IllegalArgumentException("Phai la nam hoac nu");
    	}
        this.gender = gender;
    }

    public void setAge(int age) {
    	if(age <= 0) {
    		throw new IllegalArgumentException("Tuoi phai lon hon 0");
    	}
        this.age = age;
    }

    public abstract String makeSound();
    public abstract String move();
    public abstract boolean isMammal();

  }

