public class ArmstrongNum {
    public static int power(int a, int b){
        int pow=1;
        while(b>0){
            pow=pow*a;
            b--;
        }
        return pow;
    }
    public static int count(int n){
        int count=0;
        while(n>0){
            int lastDigit=n%10;
            count++;
            n=n/10;
        }
        return count;
    }
    public static boolean digit(int n){
        int orgNum=n;
        int cot=count(n);
       int sum=0;
        while(n>0){
            int lastDigit=n%10;
            sum=sum+power(lastDigit, cot);
           n=n/10; 
        }
        return sum==orgNum;
    }
    public static void main(String[] args) {
        System.out.println(digit(153));
        
    }
}
