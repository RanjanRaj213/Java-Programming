public class p20automorphicno{
    public static void main(String[] args){
        int n=25;
        int sq=n*n;
       // int count=0;
        int div=1;

        for(int i=n;i>0;i/=10){
           div*=10;
        }
       if(sq%div==n){
        System.out.println("AUTOMORPHIC NO");
       }
       else{
        System.out.println("NOT A AUTOMORPHIC NO");
       }
    }
}