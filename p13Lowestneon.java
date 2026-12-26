public class p13Lowestneon{
    public static void main(String[] args){
       
      for(int j=1; j<=500;j++){
        int n=j;
        int sq=n*n;
        int sum=0;

        while(sq>0){
            sum+=sq%10;
            sq/=10;
        }
        if(n==sum){ System.out.println(j+"NEON");
        break;}
        
       }
    }
}