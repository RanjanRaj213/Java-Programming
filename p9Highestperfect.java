public class p9Highestperfect{
    
    public static void main(String[] args){
        for(int j=500; j>=1;j--){
        int n=j;
        int sum=0;
        int i=1;
        while(i<=n/2){
            if(n%i==0)
            sum+=i;
            i++;
        }
        if(sum==n){
        System.out.println( j+"is a perfect no");
        break;}
        }
    }
}
