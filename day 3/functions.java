import java.util.Scanner;
class functions{
    static int add(int a,int b){
        int sum=a+b;
        return sum;
    }
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter num1 numbers:");
        int num1=scan.nextInt();
         System.out.println("Enter num2 numbers:");
        int num2=scan.nextInt();
        int result=add(num1,num2);
        System.out.println("Sum: "+result);
        scan.close();
    }
}