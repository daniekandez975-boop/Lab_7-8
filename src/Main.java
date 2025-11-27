public class Main {
    public static void main(String[] args) {


        Animal[] animals = new Animal[5];

        animals[0] = new Dog("Bhoki", 5, 20.5, "Black", "German Shepherd");
        animals[1] = new Blowfish("Puffy", 2, 0.8, "Salt Water", true);
        animals[2] = new Pigeon("Sky", 1, 0.3, "Gray", "Rock Pigeon");
        animals[3] = new Fish("Nemo", 1, 0.2, "Fresh Water");
        animals[4] = new Mammal("Mammalia", 3, 15.0, "Brown");


        System.out.println("=== ANIMAL INFORMATION ===");
        for (Animal a : animals) {
            System.out.println(a);
            a.eat();
            System.out.println("Sound: " + a.getVoice());
            System.out.println("****************************");
        }


        System.out.println("\n=== MOVE() FROM AnimalMove INTERFACE ===");
        for (Animal a : animals) {
            ((AnimalMove) a).move();
        }


        System.out.println("\n=== USING STATIC AnimalName.name() ===");
        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }


        System.out.println("\n=== SLEEP() FROM AnimalBehavior INTERFACE ===");

        AnimalBehavior[] sleepers = new AnimalBehavior[3];
        sleepers[0] = new Dog("Rex", 4, 18.0, "Brown", "Bulldog");
        sleepers[1] = new Pigeon("Feather", 1, 0.25, "White", "City Pigeon");
        sleepers[2] = new Blowfish("Spiky", 1, 0.6, "Salt Water", true);

        for (AnimalBehavior ab : sleepers) {
            ab.sleep();
        }
    }
}












