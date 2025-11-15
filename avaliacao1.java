import java.util.Scanner;

public class avaliacao1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double[] notas = new double[8];
        double resultado1, resultado2,resultado3,resultado4,resultado5,resultado6,resultado7;


        for (int c =0; c<notas.length;c++){
            System.out.println("Insira a "+(c+1)+"º "+" do aluno: ");
            notas[c]= scan.nextDouble();
            while (notas[c]<0 || notas[c]>10) {
                System.out.println("nota invalida tente novamente: ");
                notas[c] = scan.nextDouble();
            }
        }

        resultado1=notas[0]+notas[1];
        resultado2=notas[2]+notas[3];
        resultado4=resultado1+resultado2;
        resultado5=notas[4]+notas[5];
        resultado6=notas[6]+notas[7];
        resultado7=resultado5+resultado6;

        System.out.println("1º bimestre: "+resultado1/2);
        System.out.println("2º bimestre: "+resultado2/2);
        System.out.println("1º semestre: "+resultado4/4);
        System.out.println("==================");
        System.out.println("3º bimestre: "+resultado5/2);
        System.out.println("4º bimestre: "+resultado6/2);
        System.out.println("2º semestre: "+resultado7/4);
        System.out.println("====================");
        System.out.println("media final "+(resultado4+resultado7)/8);











    }
}
