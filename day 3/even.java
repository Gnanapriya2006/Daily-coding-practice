class even{
    static boolean add(int n){
        if(n%2==0){
            return true;
        
        }
        else{
            return false;
        }

    }
    public static void main(String[] args){
        int num=10;
        boolean result=add(num);
        if (result){
            System.out.println(num+" is even");
        }
        else{
            System.out.println(num+" is odd");
        }
    }
}