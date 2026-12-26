//   a
//  b1c
// d234e
// f56789g
// hijklmnop




class p31starnumberhollow{
     public static void main(String[] args){
        int n=5;
        char ch='a'; 
        int sp=n/2;  
        int st=1;
        int num=1;
        

        for(int i=1;i<=n;i++){

            for(int j=1;j<=sp;j++){
                System.out.print(" ");
            }

            for(int k=1;k<=st;k++){
                
                if(k==1||k==st ||i==n){
                System.out.print( ch);
                ch++;}
                else{
                     System.out.print(num );
                     num++;
                }
            }
           
            st+=2;
            sp--;
            System.out.println();
        }
        }
}