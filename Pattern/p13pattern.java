public class p13pattern{
      public static void main(String[] args){
        int n=5;
        int col=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=col;j++){
               System.out.print(" * ");
            }
            col--;
            System.out.println( );
        }
    }
}
 *  *  *  *  * 
 *  *  *  * 
 *  *  * 
 *  * 
 * 