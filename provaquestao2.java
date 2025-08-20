import java.util.Scanner;
public class provaquestao2 {
public static void main (String[] args)
{
    Scanner sc = new Scanner (System.in);
    //Entrada de temperatura em Celcius
    System.out.print ("Digite a temperatura em Celcius: ");
    double celcius = sc.nextDouble();
    //Conversões
    double Fahrenheit = (celcius * 9/ 5) + 32;
    double Kelvin = celcius + 273.15;
    //Exibição de resultados
    System.out.println("\nResultados : ");
    System.out.println("Temperatura em Celcius: " + celcius + " C°");
    System.out.println("Temperatura em Fahrenheit : " + Fahrenheit + " F°");
    System.out.println("Temperatura em Kelvin: " + Kelvin + "K");








}
}
