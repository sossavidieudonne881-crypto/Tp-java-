
		import java.util.Scanner;

public class Resultat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez la note 1 : ");
        double note1 = scanner.nextDouble();
        
        System.out.print("Entrez la note 2 : ");
        double note2 = scanner.nextDouble();
        
        System.out.print("Entrez la note 3 : ");
        double note3 = scanner.nextDouble();
        
        double moyenne = (note1 + note2 + note3) / 3;
        System.out.println("Moyenne : " + moyenne);
        
        if (moyenne >= 10) {
            System.out.println("Résultat : Admis");
        } else {
            System.out.println("Résultat : Ajourné");
        }
        
        scanner.close();
    }
}
	
