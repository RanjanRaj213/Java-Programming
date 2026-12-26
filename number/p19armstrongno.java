public class p19armstrongno{
    public  static void main(String[] args){
        for(int i=100; i<=500;i++){
            int n=i;
            int m=n;
            int sum=0;
            int count=0;

            while(n>0){
                n/=10;
                count++;
            }
            n=m;
            while(n>0){
                int r=n%10;
                sum+=Math.pow(r,count);
                n/=10;
            }
            if(sum==m)
            System.out.print(m+" ");
        }
    }
}