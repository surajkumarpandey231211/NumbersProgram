import java.util.Scanner;
public class SumOfPrimeNum {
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
    int n= sc.nextInt();
    int sum=0;
    int count=0;
    for(int i=2; i<=n; i++){
        if(isPrime(i)){
            System.out.print(i+" ");
            count++;
            sum=sum+i;
        }
    }
    System.out.println("Count of prime number is :"+ count);
    System.out.println("Sum of prime number is :"+sum);
    
   } 
}
