//   a
//  bcd
// efghi
// jklmnop
// qrstuvwxy

class p29staralpbhabet{
    public static void main(String[] args){
        int n=5;
        char ch='a'; 
        int sp=n/2;  
        int st=1;
        

        for(int i=1;i<=n;i++){

            for(int j=1;j<=sp;j++){
                System.out.print(" ");
            }

            for(int k=1;k<=st;k++){
                System.out.print( ch);
                ch++;
            }
            st+=2;
            sp--;
            System.out.println();
        }
        }
}