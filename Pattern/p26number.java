public class p26number{
    public static void main(String[] args){
        int n=5;
        int st=n;

        for(int i=1;i<=n;i++){

            for(int j=1;j<=st;j++){
            System.out.print(j);
            }
             
             st--; 
             System.out.println();
        }
    }
}
// 12345
// 1234
// 123
// 12
// 1