import java.util.Scanner;
public class p17thirdspy{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a starting no");
        int st=sc.nextInt();
        System.out.println("Enter a END no");
        int end=sc.nextInt();

int count=0;
for (int i=st; i<=end;i++){
int num=i;
int sum=0;
int prod=1;

while(num>0){
    int r=num%10;
    sum+=r;
    prod=prod*r;
    num/=10;
}
if(sum==prod){
    count++;

    if(count==3){
    System.out.println(i);}
}
    }
    }
}