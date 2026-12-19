import java.util.Scanner;
public class swap {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the number a:");
        int a=scan.nextInt();
        System.out.println("enter the number b:");
        int b=scan.nextInt();
        int temp=a;
        a=b;
        b=temp; 
        System.out.println("a after swapping:"+a);
        System.out.println("b after swapping:"+b);
        scan.close();   
    }    
}
