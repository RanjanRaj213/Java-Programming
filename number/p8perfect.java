public class p8perfect{
    public static void main(String[] args){
        int n=6;
        int sum=0;
        int i=1;
        while(i<=n/2){
            if(n%i==0)
            sum+=i;
        i++;
        }
        if(sum==n)
        System.out.println("is a perfect no");

        else System.out.println("Not a perfect no");
    }
}