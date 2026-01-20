import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String continuar = "s";

        while(continuar.equalsIgnoreCase("s")){

            System.out.print("Qual seu nome ?");
            String nome = scanner.nextLine();

            System.out.print("Qual seu salario mensal ?");
            String salarioString = scanner.nextLine();
            double salarioDouble = Double.parseDouble(salarioString);

            System.out.print("Qual seu peso ?");
            String pesoString = scanner.nextLine();
            double pesoDouble = Double.parseDouble(pesoString);

            System.out.print("Qual sua altura ?");
            String alturaString = scanner.nextLine();
            double alturaDouble= Double.parseDouble(alturaString);

            double imc = pesoDouble / (alturaDouble * alturaDouble);

            double trintaPorcento = salarioDouble * 0.30;
            double lazerDinheiro = salarioDouble * 0.25;
            String imcFormatado = String.format("%.2f", imc);
            System.out.println("Óla " +nome+ " tudo bem? Nossa empresa fez alguns" +
                    " exames com as suas informações e chegamos a conclusão que seu Imc é " +
                     imcFormatado);

            if (imc <= 18.5){
                System.out.println("Classificação: Abaixo do Peso!");
            } else if (imc > 18.5 && imc < 24.9){
                System.out.println("Classificação: Peso normal!");
            } else if (imc >= 25){
                System.out.println("Classificação: Sobrepeso");
            }

            System.out.println("Nossa empresa também calculou os seus " +
                    "gastos referente ao seu salario," +
                    " e chegamos a conclusão que " +
                    "30% do seu salario é equivalente à " + trintaPorcento +
                    " portanto, você só pode gastar" +
                    " com lazer, cerca de " + lazerDinheiro);

            System.out.println("\nDeseja calcular para alguma outra pessoa ? (s/n): ");
            continuar = scanner.nextLine();
        }

        scanner.close();









    }
}
