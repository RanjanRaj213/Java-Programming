 
 
//   *       *       *       *       *       *       *       *       * 
//          *                                               * 
//                  *                               * 
//                          *               * 
//                                  * 
 class p19pattern{
    public static void main(String[] args){
        int n=5;
        int sp=0;
        int st=9;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=sp;j++){
                System.out.print( "  "+"\t");
            }
            for(int k=1;k<=st;k++){

                if(k==st||i==1||k==1)
                System.out.print(" * " +"\t");

                else
                System.out.print(" "+"\t");
            }
            System.out.println();
            sp++;
            st-=2;
        }
    }
}