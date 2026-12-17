import java.util.Scanner;
public class evenodddigit {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=scan.nextInt();
        int even=0;
        int odd=0;
        while(n>0){
            int d=n%10;
            if(d%2==0){
                even++;
            }else{
                odd++;
            }
            n=n/10;

        }
        System.out.println(even);
        System.out.println(odd);
        scan.close();
    }
    
}
