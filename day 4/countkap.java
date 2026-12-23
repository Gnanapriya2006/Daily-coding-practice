import java.util.Scanner;
class countkap{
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
        long left=square/divisor;
        long right=square%divisor;
        return(right>0 && left+right==n);
        }
        public static void main(String[] args){
            Scanner scan=new Scanner(System.in);
            long l=scan.nextLong();
            long r=scan.nextLong();
            int count=0;
            for(long i=l;i<=r;i++){
                if(iskaprekar(i)){
                    count++;
                }
            }
            System.out.println(count);
    }
}