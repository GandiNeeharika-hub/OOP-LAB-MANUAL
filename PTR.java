import java.util.Scanner;
public class PTR {
    public static void main(String[] args){
        Scanner Money = new Scanner(System.in);
        System.out.println("----Calculating Principal Interest----");
       
        System.out.println("Enter the Principal amount :");
         float principal= Money.nextFloat();
         System.out.println("Enter the Time Period(in years) :");
          float Time= Money.nextFloat();
         System.out.println("Enter the Rate Percentage :");
          float Rate= Money.nextFloat();
         float SI;
         SI= principal*Time*Rate/100;
         System.out.println("The simple interest amount is "+ SI);
         Money.close();
         
    }
    
}
