
		import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nombre 1 : ");
        double a = scanner.nextDouble();
        
        System.out.print("Nombre 2 : ");
        double b = scanner.nextDouble();
        
        System.out.println("Opération (+, -, *, /) : ");
        char op = scanner.next().charAt(0);
        
        double resultat;
        switch(op) {
            case '+': resultat = a + b; break;
            case '-': resultat = a - b; break;
            case '*': resultat = a * b; break;
            case '/': 
                if(b != 0) resultat = a / b;
                else {
                    System.out.println("Division par zéro !");
                    scanner.close();
                    return;
                }
                break;
            default:
                System.out.println("Opération invalide !");
                scanner.close();
                return;
        }
        
        System.out.println(a + " " + op + " " + b + " = " + resultat);
        scanner.close();
    }
}
	
