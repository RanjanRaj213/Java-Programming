
//  *   *   *   *   *  
//    *   *   *   *  
//      *   *   *  
//        *   *  
//          *  
public class p15pattern{
     public static void main(String[] args){
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=5;j++){
                if(i>j) 
                System.out.print(""+"\t");
               else
               System.out.print("*"+"\t");
            }
            System.out.println( );
        }
    }
}