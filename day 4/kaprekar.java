import java.util.Scanner;
class kaprekar{
    static boolean iskaprekar(long n){
        if(n<=0){
            return false;
        }
        long square=n*n;
        long divisor=10;
        long temp=n;
        while(temp>=10){
            divisor=divisor*10;
            temp=temp/10;
        }
        long right=square%divisor;
        long left=square/divisor;
        return(right>0&&left+right==n);
    }
        public static void main(String[] args){
            Scanner scan=new Scanner(System.in);
            System.out.println("enter a number:");
            long n=scan.nextLong();
            if(iskaprekar(n)){
                System.out.println("kaprekar number");
            }
            else{
                System.out.println("not a kaprekar");
            }
        }
    }
