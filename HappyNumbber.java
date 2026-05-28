public class HappyNumbber {
    public static int EachDigit(int n){
        int sum=0;
        while(n>0){
            int lastDigit=n%10;
            sum=sum+(lastDigit*lastDigit);
            n=n/10;
        }
        return sum;
        
    }
    public static void Sum(int n){
        while (n != 1 && n != 4) {

            n = EachDigit(n);
        }
        if(n==1){
        System.out.println("Happy num");
        }
        else{
            System.out.println("Not a happy num");
        }
    }
    public static void main(String[] args) {
        
    Sum(19);
    }
}
