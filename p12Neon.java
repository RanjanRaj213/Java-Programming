public class p12Neon{
    public static void main(String[] args){
        int n=9;
        int sq=n*n;
        int sum=0;

        while(sq>0){
            sum+=sq%10;
            sq/=10;
        }
        if(n==sum) System.out.println("NEON");
        else
        System.out.println(" NOT NEON");
    }
}