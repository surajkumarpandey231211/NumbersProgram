public class PerfectNum {
    public static void perfectNum(int n){
        int orgNum=n;
        int sum=0;
        int i=1;
        while(n>0){
            if(n%i==0){
                sum=sum+i;
            }
            n=n/10;
        }
        if(orgNum==sum){
            System.out.println();
        }
    }
    public static void main(String[] args) {
        
    }
}
