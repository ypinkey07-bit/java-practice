import java.util.Scanner;
public class Scaner{
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);

        System.out .println("Enter your full name=");
        String name =sc.nextLine();
        
        System.out .println("Enter your college name=");
        String college=sc.nextLine();
        
        System.out .println("Enter your marks=");
        int marks =sc.nextInt();
        
        System.out .println("Enter your persentage=");
        double Persentage =sc. nextDouble();


        System.out .println(".............................student details............................");

        System.out .println("name"+name);
        System.out .println("college name"+college);
        System.out .println("persentage"+ Persentage);
        System.out .println("marks"+marks);


        sc.close();
        




        

        


    }
}