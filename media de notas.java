import java.util.Scanner;

public class Exercicio {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("digite duas notas:");
       double nota1 =sc.nextDouble();
       double nota2 =sc.nextDouble();
       
       double media =(nota1+nota2)/2;
       
       if(media >= 70) {
    	   System.out.println("Aprovado");
       }
       else if(media >= 50) {
    	   System.out.println("Recuperaçao");
       }
       else {
    	   System.out.println("Reprovado");
       }


       
        sc.close();
    }
}  