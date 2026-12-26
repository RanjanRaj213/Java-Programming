public class p18strongrange{
    public static void main(String[] args){
        for(int n=1;n<=500;n++){
           //int n=i;
           int sum=0;
            for(int j=n; j>0; j/=10){
               
                int r=j%10;
                int fact=1;

                for(int f=1;f<=r;f++){
                    fact*=f;
                }
                    sum+=fact;
            }
            if(sum==n){
                System.out.println(n+"strong number");
            }
   }
}
}