public class Dog extends Mammal implements AnimalBehavior, AnimalMove, AnimalName {

    private String breed;


    public Dog() {}

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    public Dog(Dog other) {
        super(other);
        this.breed = other.breed;
    }


    public void eat() {
        System.out.println(getName() + " eats dog food.");
    }


    public String getVoice() {
        return "Woof Woof!";
    }


    public void sleep() {
        System.out.println(getName() + " sleeps curled up like a dog.");
    }


    @Override
    public void move() {
        System.out.println("Dog runs.");
    }


    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }



    public String toString() {
        return "Dog: " + super.toString() + ", Breed: " + breed;
    }
}
