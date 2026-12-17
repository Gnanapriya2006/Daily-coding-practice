import java.util.Scanner;
class sumdigit {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=scan.nextInt();
    int sum=0;
    while(n>0){
        int d=n%10;
        sum=sum+d;
        n=n/10;

    }
    System.out.println("Sum of digits: "+sum);
    scan.close();

    }


}
    