                //                 1 
                //         1       2       1 
                // 1       2       3       2       1 
                //         1       2       3 
                //                 1 

class p33starnumberreverse{
     public static void main(String[] args){
        int n=5;
        int sp=n/2;
        int st=1;
        for(int i=1;i<=n;i++){
             int p=1;

            for(int j=1;j<=sp;j++){
                System.out.print(" " +"\t");
            }
            for(int k=1;k<=st;k++){
                if(k<=i){
                    System.out.print(k+" "+"\t");
                    p=k;
                }
                else{
                     System.out.print(--p+" "+"\t");
                }
            }
             System.out.println();

             if(i<=n/2){
             sp--;
             st+=2;}
             else{
                sp++;
                st-=2;
             }

        }
    }
}