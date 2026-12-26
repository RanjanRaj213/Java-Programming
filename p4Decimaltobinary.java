public class p4Decimaltobinary{
    public static void main(String[] args){
        int n=12;
        int bin=0;
        int div=1;

        while(n>0){
            int r=n%2;
            bin+=(r*div);
            div*=10;
            n/=2;
        }
        System.out.println(bin);
    }
}