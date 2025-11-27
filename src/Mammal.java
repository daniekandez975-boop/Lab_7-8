public class Mammal extends Animal implements AnimalMove {

    private String furColor;

    public Mammal() {}

    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    public Mammal(Mammal other) {
        super(other.getName(), other.getAge(), other.getWeight());
        this.furColor = other.furColor;
    }

    public String getFurColor() { return furColor; }
    public void setFurColor(String furColor) { this.furColor = furColor; }



    public void eat() {
        System.out.println(getName() + " eats general mammal food.");
    }


    public String getVoice() {
        return "Generic mammal sound.";
    }


    public String toString() {
        return "Mammal: " + super.toString() + ", Fur Color: " + furColor;
    }
}
