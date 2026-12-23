import java.util.Scanner;
class lrkap{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        long n=scan.nextLong();
        if(n<=0){
            System.out.println(-1);
            return;
        }
        long square=n*n;
        long divisor=10;
        long temp=n;
        while(temp>=10){
            divisor=divisor*10;
            temp=temp/10;

        }
        long left=square/divisor;
        long right=square%divisor;
        if(right>0 && left+right==n){

        
        System.out.println("left="+left);
        System.out.println("rightt="+right);
        }
        else{
            System.out.println(-1);
        }


    }
}