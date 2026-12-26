public class p15Neonrange{
    public static void main(String[] args){
       
       int st=2;
       int end=500;

       while(st<=end){
        int n=st;
        int sq=n*n;
        int sum=0;

        while(sq>0){
            sum+=sq%10;
            sq/=10;
        }
        if(n==sum) System.out.println( st+"NEON");
        st++;
       }
    }
}