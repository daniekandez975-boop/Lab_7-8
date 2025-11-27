public class Blowfish extends Fish implements AnimalBehavior, AnimalMove, AnimalName {

    private boolean poisonous;


    public Blowfish() {}

    public Blowfish(String name, int age, double weight, String waterType, boolean poisonous) {
        super(name, age, weight, waterType);
        this.poisonous = poisonous;
    }

    public Blowfish(Blowfish other) {
        super(other.getName(), other.getAge(), other.getWeight(), other.getWaterType());
        this.poisonous = other.poisonous;
    }


    public void eat() {
        System.out.println(getName() + " eats small crustaceans.");
    }


    public String getVoice() {
        return "Blowfish makes quiet water sounds.";
    }



    public void sleep() {
        System.out.println(getName() + " sleeps floating slowly.");
    }



    public void move() {
        System.out.println("Blowfish swims.");
    }


    public boolean isPoisonous() { return poisonous; }
    public void setPoisonous(boolean poisonous) { this.poisonous = poisonous; }


    public String toString() {
        return "Blowfish: " + super.toString() + ", Poisonous: " + poisonous;
    }
}
