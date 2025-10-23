//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        Refuge refuge= new Refuge(5);
        refuge.ajouterAnimal(new Chien("rex",2));
        refuge.ajouterAnimal(new Chat("leo",5));
        refuge.ajouterAnimal(new Chien("max",10));
        refuge.ajouterAnimal(new Chat("lou",5));
        refuge.ajouterAnimal(new Chien("stan",6));
        refuge.ajouterAnimal(new Chien("rex",2));
        System.out.println("lISTE DES ANIMAUX");
        refuge.afficherAnimaux();
        System.out.println("le nombre de chien est de:"+refuge.compterAnimaux("Chien"));
        System.out.println("le nombre de chat est de:"+refuge.compterAnimaux("Chat"));
        System.out.println("l animal le plus age est:"+refuge.trouverPlusAge());
        System.out.println("l age moyen est de:"+refuge.ageMoyen());


    }
}