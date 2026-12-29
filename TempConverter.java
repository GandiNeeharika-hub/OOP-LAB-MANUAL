import java.util.Scanner;
public class TempConverter {
    public static void main(String[] args){
        Scanner Myobj = new Scanner (System.in);
        System.out.print("Enter the temperature in Celsius:");

        double Celsius = Myobj.nextDouble();
        double Fahrenheit = (Celsius*9/5) + 32;
        System.out.println("Temperature in Farenheit : " + Fahrenheit);
        Myobj.close();

    }

     
}
