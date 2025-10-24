import java.util.Scanner;
public class Salario {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 

        System.out.print ("Quanto você ganha por hora? ");
        double valor_hora  = input.nextDouble ();

        System.out.print ("Quantas horas você trabalha por mês? ");
        double horas_mes = input.nextDouble ();

        Double salario = valor_hora * horas_mes;

        System.out.println ("Seu salário é de R$" + salario);

        input.close ();

    }
}