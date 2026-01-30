import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        /*System.out.printf("Age: %d%n", 20);
        System.out.printf("Student: %s, Age: %d, GPA: %.1f%n", "Ali", 21, 3.7);*/
        /// Student
        /*System.out.print("Name: ");
        Scanner input=new Scanner(System.in);
        String sname=input.nextLine();

        System.out.print("Age: ");
        int year=input.nextInt();

        System.out.print("Years of study: ");
        int yyear= input.nextInt(); input.nextLine();

        System.out.print("Dream job: ");
        String job=input.nextLine();
        System.out.printf("Name: %s, Age: %d, Years of study: %d, Dream job: %s%n", sname, year, yyear, job);*/

        /// Primitive Table
        /*System.out.printf("------------------------------------ %n      Java's Primitive Table %n");
        System.out.printf("      (printf table example) %n------------------------------------ %n");
        System.out.printf("| %s | %s | %s | %n", "CATEGORY  ", "NAME    ", "BITS");
        System.out.printf("------------------------------------ %n");
        System.out.printf("| %-10s | %-8s | %04d | %n", "Floating", "double", 64);
        System.out.printf("| %-10s | %-8s | %04d | %n", "Floating", "float", 32);
        System.out.printf("| %-10s | %-8s | %04d | %n", "Integral", "long", 64);
        System.out.printf("| %-10s | %-8s | %04d | %n", "Integral", "int", 32);
        System.out.printf("| %-10s | %-8s | %04d | %n", "Integral", "char", 16);
        System.out.printf("| %-10s | %-8s | %04d | %n", "Integral", "short", 16);
        System.out.printf("| %-10s | %-8s | %04d | %n", "Integral", "byte", 8);
        System.out.printf("| %-10s | %-8s | %04d | %n", "Boolean", "boolean", 1);
        System.out.printf("----------------------------------- %n");*/

        /// Problem 5
        /*System.out.print("Enter the length of sides and height of triangle: ");
        Scanner input=new Scanner(System.in);
        int side=input.nextInt();
        int height=input.nextInt();
        double area=Math.sqrt(3)/4*side*side, volume=area*height;
        System.out.printf("The area is: %f%n", area);
        System.out.printf("The volume is: %f%n", volume);*/

        /// Problem 6
        /*System.out.print("Please enter only the cost of the meal: ");
        Scanner input=new Scanner(System.in);
        double mealcost=input.nextDouble();
        double tax=mealcost*0.12;
        double tips=mealcost*0.18;
        System.out.printf("Tax amount: %f%nTip amount: %f%nTotal cost: %f%n", tax, tips, mealcost+tax+tips);*/

        /// Problem 7
        /*System.out.print("Enter the Driving distance (km): ");
        Scanner input= new Scanner(System.in);
        double distance=input.nextDouble();

        System.out.print("Enter kms per litre: ");
        double efficiency= input.nextDouble();

        System.out.print("Enter price per litre: ");
        double price= input.nextDouble();

        double totalcost=distance/efficiency*price;
        System.out.printf("The cost of driving is: %f%n", totalcost);*/

        /// Problem 8
        System.out.print("Enter an 4-digit integer: ");
        int num=input.nextInt();
        int sum=0;

        for (int i = 0; i < 4; i++) {
            int temp=num%10;
            sum+=temp;
            num/=10;
        }
        System.out.printf("The sum is: %d%n", sum);
    }
}