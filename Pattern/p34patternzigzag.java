// 1       2       3       4       5
// 10      9       8       7       6
// 11      12      13      14      15
// 20      19      18      17      16
// 21      22      23      24      25
class p34patternzigzag{
    public static void main(String[] args){
        // int n=5;
        // for(int i=1;i<=n;i++){
        //     if(i%2!=0){
        //         int k=n*i;
        //         for(int j=n;j>=1;j--){
        //             System.out.print(k--);
        //         }
        //     }
        //       else{
        //         int k=n*i;
        //         for(int j=1;j<=n;j++){
        //             System.out.print(k++);
        //         }
        //     }
        //     System.out.println();
        // }

        int n = 5;
        int k = 1;

        for (int i = 1; i <= n; i++) {

            if (i % 2 != 0) {

                for (int j = 1; j <= n; j++) {
                    System.out.print(k++ + "\t");
                }

            } else {

                k = k + n - 1;

                for (int j = 1; j <= n; j++) {
                    System.out.print(k-- + "\t");
                }

                k = k + n + 1;
            }

            System.out.println();
        }
    // }}



    }
}