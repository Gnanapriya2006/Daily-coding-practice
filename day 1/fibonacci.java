import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=scan.nextInt();
        int a=0;
        int b=1;
        int i=1;
        while(i<=n){
            System.out.println(a+" ");
            int c=a+b;
            a=b;
            b=c;
            i++;
        }
        scan.close();
    }
    
}
