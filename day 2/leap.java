import java.util.Scanner;
public class leap {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the year:");
        int year=scan.nextInt();
        if(year%400==0||(year%4==0 && year%100 !=0)){
            System.out.println("this is leap year");
        }
        else{
            System.out.println("not a leap year");
        }
        scan.close();   
    }
    
}
