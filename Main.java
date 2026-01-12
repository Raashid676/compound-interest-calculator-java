import java.util.Scanner;
public class Main {
    public static void main(String [] args) {
        //compound interest calculator
        Scanner sc = new Scanner(System.in);

        double principle;
        double rate;
        int  timesCompounded;
        int years;
        double amount;


        System.out.print("Enter The principle amount:   ");
        principle = sc.nextDouble();


        
        System.out.print("Enter the Rate in %:  ");
        rate = sc.nextDouble() / 100;

        System.out.print("Enter the times compounded per year:  ");
        timesCompounded = sc.nextInt();

        System.out.print("Enter the years: ");
        years = sc.nextInt();

        amount = principle * Math.pow( 1 + rate / timesCompounded,   timesCompounded * years);

        System.out.println("The amount after " + years + " " +  "is" + " " +  amount );


        sc.close();

    }
}