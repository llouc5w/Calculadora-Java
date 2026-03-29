import java.util.Scanner;
public class calculadora {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        
        
        numero num1 = new numero(); 
        numero num2 = new numero(); 
        numero resultado = new numero();

        System.out.println("Digite o primeiro numero: ");
        num1.setValor(sc.nextInt());

        System.out.println("Digite a operacao desejada: +, -, *, /");
        String operacao = sc.next();
       
        System.out.println("Digite o segundo numero: ");
        num2.setValor(sc.nextInt());
        
        
        if (operacao.equals("+")){
        resultado.setValor(num1.getValor() + num2.getValor());
        System.out.printf("O resultado da soma e: %d", resultado.getValor());
        }
        else if (operacao.equals("-")){
          resultado.setValor(num1.getValor() - num2.getValor());
        System.out.printf("O resultado da subtracao e: %d%n", resultado.getValor());   
        }
        else if (operacao.equals("*")){
          resultado.setValor(num1.getValor() * num2.getValor());
          System.out.printf("O resultado da multiplicacao e: %d%n", resultado.getValor());
        }
        else if (operacao.equals("/")){
          resultado.setValor(num1.getValor() / num2.getValor());
          System.out.printf("O resultado da divisao e: %d%n", resultado.getValor());
        }
        else {
            System.out.println("Operacao invalida %n");
        }
        System.out.println("Deseja fazer outra operação? %n ");
        String resposta = sc.next().toLowerCase();
        if (resposta.equals("sim")) {
            main(args);
        }

        else {
        System.out.println("tchauuuu");
        }
    }
}
