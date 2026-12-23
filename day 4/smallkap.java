import java.util.Scanner;
class smallkap{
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
            long n=scan.nextLong();
            long i=n+1;
            while(true){
                if(iskaprekar(i)){
                    System.out.println(i);
                    break;
                }
            
            i++;
            }
          
    }
}