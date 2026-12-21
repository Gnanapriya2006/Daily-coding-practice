import java.util.Scanner;
class fact{
    static long factorial(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;
    }
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=scan.nextInt();
        long result=factorial(num);
        System.out.println("Factorial  is: "+result);
        scan.close();
    }
}
