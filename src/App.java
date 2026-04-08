import java.util.Scanner;


public class App {
    public static double calcularIMC(double peso, double altura) {
    return peso / (altura*altura);
    }

    public static String classificarIMC(double imc) {
        String classificacao;

        if (imc < 18.5) {
               classificacao = "abaixo do peso";
        } else if (imc <= 24.9) {
               classificacao = "peso normal";  
        } else if (imc <= 29.9) {
               classificacao = "sobrepeso";   
        } else if (imc <= 34.9) {
               classificacao = "obesidade grau 1"; 
        } else if (imc <= 39.9) {
               classificacao = "obesidade grau 2";
        } else {
               classificacao = "obesidade grau 3";
        }

        return classificacao;     
    }


    public static void main(String[] args) throws Exception {      
          java.util.Scanner entrada = new Scanner(System.in);
    

          System.out.println("Qual o seu peso(em kg) e sua altura(em metros): ");    
          double peso = entrada.nextDouble();
          double altura = entrada.nextDouble();

          double imc = calcularIMC(peso, altura);
          System.out.println(classificarIMC(imc));
          entrada.close();
    }
}
