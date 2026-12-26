import java.util.Scanner;
public class p16spy{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a starting no");
        int st=sc.nextInt();
        System.out.println("Enter a END no");
        int end=sc.nextInt();

for (int k=st; k<=end;k++){
int num=k;
int sum=0;
int prod=1;

while(num>0){
    int r=num%10;
    sum+=r;
    prod=prod*r;
    num/=10;
}
if(sum==prod){
System.out.println(k);}

}
    }
    
}