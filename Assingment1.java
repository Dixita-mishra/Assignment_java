import java.util.Scanner;
public class Practice {
    public static void main(String args[]){
        //WAP to find the sum of first n natural numbers
        int n,sum=0;;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the desired number");
        n=sc.nextInt();
        for(int i=1;i<=n;i++){

            sum+=i;
            
    }System.out.println("The sum of first "+n+" natural number is: "+sum);

    //WAP to print the multiplication table of a given number
    System.out.println("Enter the number to print its multiplication table");
    n=sc.nextInt();
    for(int i=1;i<=10;i++){
        System.out.println(n+" x "+i+" = "+(n*i));
        }
     //factorial of a number
     System.out.println("Enter the number to find its factorial");   
        n=sc.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
    }System.out.println("The factorial of "+n+" is: "+fact);
    //counting digits in a number
    System.out.println("Enter the number to count its digits");
    int n1=sc.nextInt();
    int temp=n1;
    int count=0;
   while(temp!=0){
    temp=temp/10;
    count++;
   }
    System.out.println("The number of digits in "+n1+" is: "+count);
    //sum of digits
    System.out.println("Enter the number to find the sum of its digits");
    int n2=sc.nextInt();
    int sum1=0;
   
    while(n2>9){
        sum1=0;
        temp=n2;
    while(temp!=0)
    {
        sum1+=temp%10;
        temp=temp/10;
    }
    n2=sum1;}
    System.out.println("The sum of digits is: "+sum1);

//pallindrome
System.out.println("Enter the number to check if it is pallindrome or not");
int n3=sc.nextInt();
 temp=n3;
int rev=0;
for(int i=1;i<=n3;i++){
    int r=n3%10;
    rev=rev*10+r;
    n3=n3/10;
    if(n3==0){
        if(rev==temp){
            System.out.println("The given number is pallindrome");
        }
        else{
            System.out.println("The given number is not pallindrome");
        }
        break;
    }
}
//fibonacci series
System.out.println("Enter the number to print fibonacci series");
int n4=sc.nextInt();
int a=0,b=1,c;
System.out.print(a+" "+b);
for(int i=3;i<=n4;i++){
    c=a+b;
    System.out.print(" "+c);
    a=b;
    b=c; 
}
System.out.println();
//prime number
System.out.println("Enter the number to check for prime");
int n5=sc.nextInt();
int check=0;
for(int i=1;i<=Math.sqrt(n5);i++){
    if(n5%i==0){
        check++;
    }
}
if(check==1){
    System.out.println("The given number is prime");
}
else{
    System.out.println("The given number is not prime");
}
//armstrong number
System.out.println("Enter the number to check for armstrong");
int n6=sc.nextInt();
temp=n6;
int arm=0;
while(temp!=0){
    int r=temp%10;
    arm=arm+(r*r*r);
    temp=temp/10;
}
if(arm==n6){
    System.out.println("The given number is armstrong");
}
else{
    System.out.println("The given number is not armstrong");
}
//strong number
System.out.println("Enter the number to check for strong number");
int n7=sc.nextInt();
temp=n7;
int strong=0;
while(temp!=0){
    int r=temp%10;
    int fact1=1;
    for(int i=1;i<=r;i++){
        fact1*=i;
    }
    strong+=fact1;
    temp=temp/10;
}
if(strong==n7){
    System.out.println("The given number is strong number");
}
else{
    System.out.println("The given number is not strong number");
}
//pythegorean triplet
System.out.println("Enter the three sides of triangle to check for pythagorean triplet");
int a1=sc.nextInt();
int b1=sc.nextInt();
int c1=sc.nextInt();
if((a1*a1)+(b1*b1)==(c1*c1) || (b1*b1)+(c1*c1)==(a1*a1) || (c1*c1)+(a1*a1)==(b1*b1)){
    System.out.println("The given sides form a pythagorean triplet");
}
else{
    System.out.println("The given sides do not form a pythagorean triplet");
}}
}