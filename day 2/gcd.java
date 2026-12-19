import java.util.Scanner;
class gcd{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter two numbers to find GCD:");
        int a=scan.nextInt();
        int b=scan.nextInt();
        int gcd=1;
        for(int i=1;i<=a && i<=b;i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }
        System.out.println("GCD = " + gcd);
        scan.close();
    }
}