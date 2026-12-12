 public class p28number{
    public static void main(String[] args){
        int n=5;

        for(int i=n;i>=1;i--){
            for(int j=1;j<=n;j++){

                if(i>j)
                System.out.print(" ");

                else
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

//     5
//    45
//   345
//  2345
// 12345
 int n=5;
        int sp=n-1;
        int st=1;
        int num=1;


        for(int i=1;i<=n;i++){
            for(int j=1;j<=sp;j++){
                System.out.print(' ');
                num++;
            }
            for(int k=1;k<=st;k++){
                System.out.print(num++);
            }
            sp--;
            st++;
            num=1;
            System.out.println();
        }