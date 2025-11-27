public class Fish extends Animal implements AnimalMove {

    private String waterType;

    public Fish() {}

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(Fish other) {
        super(other.getName(), other.getAge(), other.getWeight());
        this.waterType = other.waterType;
    }


    public void eat() {
        System.out.println(getName() + " eats algae.");
    }


    public String getVoice() {
        return "Fish makes bubbling sounds.";
    }



    public void move() {
        System.out.println("Fish swims.");
    }

    public String getWaterType() { return waterType; }
    public void setWaterType(String waterType) { this.waterType = waterType; }

    public String toString() {
        return "Fish: " + super.toString() + ", Water type: " + waterType;
    }
}
