public class Chien extends Animal{
    public Chien(String nom, int age) {
        super(nom, age);
    }

    @Override
    public void parler() {
        System.out.println("Wouf Wouf");
    }
}
