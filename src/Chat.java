public class Chat extends Animal{
    public Chat(String nom, int age) {
        super(nom, age);
    }

    @Override
    public void parler() {
        System.out.println("Miaou");
    }
}