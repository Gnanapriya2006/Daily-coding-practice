import java.util.Scanner;
public class palindrome {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=scan.nextInt();
        int original=n;
        int rev=0;
        while(n>0){
            int d=n%10;
            rev=rev*10+d;
            n=n/10;

        }
        if (original==rev){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");

        }
        scan.close();

    }
    
}
