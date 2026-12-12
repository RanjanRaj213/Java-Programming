public class p11pattern{
    public static void main(String[] args){
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j==i||j==1||j==n||i+j==n+1)
                System.out.print("*" +"\t");

                else
                System.out.print(" " +"\t");
            }
            System.out.println();
        }
    }
} 
// *       * 
// * *   * * 
// *   *   * 
// * *   * * 
// *       * 