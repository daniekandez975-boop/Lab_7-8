public class Bird extends Animal implements AnimalMove {

    private String featherColor;

    public Bird() {}

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(Bird other) {
        super(other.getName(), other.getAge(), other.getWeight());
        this.featherColor = other.featherColor;
    }

    public String getFeatherColor() { return featherColor; }
    public void setFeatherColor(String featherColor) { this.featherColor = featherColor; }


    public void eat() {
        System.out.println(getName() + " pecks seeds or insects.");
    }

    public String getVoice() {
        return "Chirp chirp.";
    }

    public String toString() {
        return "Bird: " + super.toString() + ", Feather Color: " + featherColor;
    }
}
