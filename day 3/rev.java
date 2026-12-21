import java.util.Scanner;
class rev{
    static int reverse(int n){
        int rev=0;
        while(n>0){
            int digit=n%10;
            rev=rev*10+digit;
            n=n/10;

        }
        return rev;
    }
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=scan.nextInt();
        int result=reverse(num);
        System.out.println("Reversed number: " + result);
        scan.close();   
    }
}