import java.util.Scanner;
public class avg {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter tamil mark:");
        int tamil=scan.nextInt();
        System.out.println("Enter english mark:");
        int english=scan.nextInt();
        System.out.println("Enter maths mark:");
        int maths=scan.nextInt();
        System.out.println("Enter science mark:");
        int science=scan.nextInt();
        System.out.println("Enter social mark:");
        int social=scan.nextInt();
        int total=tamil+english+maths+science+social;
        System.out.println("Total mark is:" +total);
        int avg=total/5;
        System.out.println("Average mark is:" +avg);
        scan.close();

    }
    
}
