public class Pigeon extends Bird implements AnimalBehavior, AnimalMove, AnimalName {

    private String species;


    public Pigeon() {}

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(Pigeon other) {
        super(other.getName(), other.getAge(), other.getWeight(), other.getFeatherColor());
        this.species = other.species;
    }


    public void eat() {
        System.out.println(getName() + " pecks seeds.");
    }


    public String getVoice() {
        return "Coo Coo!";
    }


    public void sleep() {
        System.out.println(getName() + " sleeps standing on one leg.");
    }



    public void move() {
        System.out.println("Pigeon flies.");
    }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }



    public String toString() {
        return "Pigeon: " + super.toString() + ", Species: " + species;
    }
}
