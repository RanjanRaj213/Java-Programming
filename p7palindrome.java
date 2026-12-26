import java.util.Scanner;
public class p7palindrome{
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a starting no");
        int st=sc.nextInt();
        System.out.println("Enter a END no");
        int end=sc.nextInt();

int count=0;
for(int i=st; i<=end;i++){
    int n=i;
    int num=n;
    int rev=0;

    while(n>0){
        int r=n%10;
        rev=(rev*10)+r;
        n/=10;
    }
    if(num==rev){
        count++;

        if(count%2!=0)
        System.out.println(i);
    }
}
    }
}