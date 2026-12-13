import java.util.Scanner;

public class Comparison {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("ENTER THE FIRST NUMBER");
        int a= sc.nextInt();
        System.out.println("ENTER THE SECOND NUMBER");
        int b= sc.nextInt();

        System.out.println("THE  NUMVER IS GREATER "+(a>b));
        System.out.println("THE  NUMVER IS less "+(a<b));
        System.out.println("THE  NUMVER IS equals to "+(a==b));
        System.out.println("THE  NUMVER IS not equals to "+(a!=b));
        System.out.println("THE  NUMVER IS greater than or equal "+(a>=b));
        System.out.println("THE  NUMVER IS less than or equal "+(a<=b));

        sc.close();
        


}
}
