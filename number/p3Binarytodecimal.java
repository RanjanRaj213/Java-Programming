public class p3Binarytodecimal{
    public static void main(String[] args){
        int n=1100;
        int dec=0;
        int place=1;

        while(n>0){
            int r=n%10;
            dec+=(r*place);
            place*=2;
            n/=10;
        }
        System.out.println(dec);
    }
}