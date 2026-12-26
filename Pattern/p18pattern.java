

//  *       *       *       *       *       *       *       *       * 
//          *       *       *       *       *       *       * 
//                  *       *       *       *       * 
//                          *       *       * 
//                                  * 
public class p18pattern{
    public static void main(String[] args){
        int n=5;
        int sp=0;
        int st=9;

        for(int i=1;i<=n;i++){

                for(int k=1;k<=sp;k++){
                    System.out.print(""+"\t");
                }

            for(int j=1;j<=st;j++){
                System.out.print("*"+"\t");
             
            }
            System.out.println();
            sp++;
            st-=2;
            
        }
    }
}