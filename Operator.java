import java.util.Scanner;
public class Operator{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("ENTER THE FIRST NUMBER");
        int a= sc.nextInt();
        System.out.println("ENTER THE SECOND NUMBER");
        int b= sc.nextInt();


        System.out.println("*********************CALCULATING ARITHEMATIC OPERATOR****************************");

        System.out.println(a+b);
         System.out.println(a-b);
          System.out.println(a/b);
           System.out.println(a*b);
            System.out.println(a%b);

            sc.close();










  }
}