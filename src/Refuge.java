public class Refuge {
    private Animal[] animaux;
    private int nbrAnimaux;
    public Refuge(int nbrAnimaux){
        this.nbrAnimaux=0;
        this.animaux=new Animal[5];
    }
    public void ajouterAnimal(Animal A){
        if (nbrAnimaux<5){
            this.animaux[nbrAnimaux]=A;
            nbrAnimaux++;
        }
        else{
            System.out.println("le refuge est plein");
        }
    }
    public void afficherAnimaux(){
        for (int i =0;i<nbrAnimaux;i++){
            System.out.println(animaux[i].toString());
            animaux[i].parler();
        }
    }
    public int compterAnimaux(String type){
        int compteur=0;
        for (int i=0;i<nbrAnimaux;i++){
            if (animaux[i].getClass().getSimpleName().equalsIgnoreCase(type)){
                compteur++;
            }
        }
        return compteur;
    }
    public Animal trouverPlusAge(){
        if (nbrAnimaux==0) return null;
       Animal plusAge = animaux[0];
       for (int i=0;i<nbrAnimaux;i++){
           if (animaux[i].getAge()>plusAge.getAge()){
                plusAge= animaux[i];
           }
       }
       return plusAge;
    }
    public double ageMoyen(){
        int somme=0;
        for (int i=0;i<nbrAnimaux;i++){
            somme= somme+animaux[i].getAge();
        }
        return (double) somme/nbrAnimaux;
    }


}
