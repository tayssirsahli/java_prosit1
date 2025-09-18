import java.util.Scanner;

public class ZooManagement {
    int nbrCages=20;
    String zooName="my zoo";
    public void instruction1() {
        System.out.println( zooName + " comporte " + nbrCages + " cages ");
    }

    public void instruction2() {
        Scanner sc = new Scanner(System.in);
        String nom;
        int cages;
        while(true){
           System.out.println("donner le nom de zoo : ");
            nom = sc.nextLine().trim();
           if(nom.isEmpty()){
               System.out.println("Le nom du zoo ne peut pas etre vide");
           }else {
               break;
           }
       }

        while(true){
            System.out.println("donner le nombre des cages : ");

            if(sc.hasNextInt()){
               cages = sc.nextInt();
                if(cages>0){
                   break;
                }else{
                    System.out.println("le nombre des cages doit etre positif");
                }
            }else {
                System.out.println("Le nombre des cages doit etre un entier");
                sc.next();
            }
        }
        System.out.println(
                nom + " comporte " + cages + " cages");
    }
    public static void main(String[] args) {

        ZooManagement zoo = new ZooManagement();

       zoo.instruction1();
       zoo.instruction2();
    }
}
