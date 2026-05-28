public class DecimalToBin {
    public static int OctalToDec(int n){
        int oct=0;
        int count=0;
        
        while(n>0){
            int rem=n%10;
            
            oct=oct+(rem * (int)Math.pow(8,count));
            count++;
            n=n/10;
        }
        return oct;

    }
    public static void decToBin(int n){
        while (n>0) {
            int rem=n%2;
            System.out.print(rem+" ");
            n=n/2; 
        }
       
    }
    public static int binToDec(int n){
        int dec=0;
        int count=0;
        
        while(n>0){
            int rem=n%10;
            
            dec=dec+(rem * (int)Math.pow(2,count));
            count++;
            n=n/10;
        }
        return dec;
    }
    public static void main(String[] args) {
        System.out.println(binToDec(11100));
        decToBin(28);
        System.out.println();
        System.out.println(OctalToDec(25));

        
    }
}
