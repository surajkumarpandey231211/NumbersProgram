import java.util.Scanner;
public class PalindromeNum {
    public static boolean isPalindrome(int n){
        int orgNum=n;
        int rverseNum=0;
        while(n>0){
            int lastDigit=n%10;
            rverseNum=rverseNum*10+lastDigit;
           n=n/10;
        }
        return orgNum==rverseNum;
    }
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        if(n==2){
            return true;
        }
        if(n%2==0){
            return false;
        }
        for(int i=3; i<=Math.sqrt(n); i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n=sc.nextInt();
        int count=0;
        for(int i=0; i<=n; i++){
            if(isPalindrome(i) && isPrime(i)){
                System.out.print(i+" ");
            }

        }
        // System.out.println(isPalindrome(num));

    }
}
