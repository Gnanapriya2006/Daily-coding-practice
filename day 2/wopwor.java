class wopwor{
     static void palindrome(){
        for(int i=1;i<=200;i++){
            int num=i;
            int rev=0;
            while(num>0){
                int digit=num%10;
                rev=rev*10+digit;
                num=num/10;

            }
            if(i==rev){
                System.out.println("palindrome:");
            }
        }
    }
    public static void main(String[] args){
        palindrome();

    }
}