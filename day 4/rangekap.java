import java.util.Scanner;
class rangekap{
    static boolean iskaprekar(long n){
        if(n<=0){
            return false;
        }
        long square=(long)n*n;
        long divisor=10;
        long temp=n;
        while(temp>=10){
            divisor=divisor*10;
            temp=temp/10;
        }
        long right=square%divisor;
        long left=square/divisor;
        return(right>0 && left+right==n);
    } 
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the range:");
        long l=scan.nextLong();
        long r=scan.nextLong();
        for(long i=l;i<=r;i++){
            if(iskaprekar(i)){
                System.out.println(i);
            }
        }

    }

}