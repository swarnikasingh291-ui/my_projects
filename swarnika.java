import java.util.Scanner;
import java.util.Random;
public class swarnika {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       /*exercise 1
       System.out.println("enter marks");
       int m1=sc.nextInt();
       int m2=sc.nextInt();
       int m3=sc.nextInt();
       int m4=sc.nextInt();
       int m5=sc.nextInt();
       int per=(m1+m2+m3+m4+m5)/5;
       System.out.println("percentage obtained"+ per);
       //exercise 2
       Random rand=new Random();
       System.out.println("enter 0 for ROCK enter 1 for PAPER enter 2 for SCISSOR");
       int cch=rand.nextInt(3);
       System.out.println("enter choice");
       int uch=sc.nextInt();
       System.out.println("user choice="+uch);
       System.out.println("computer choice="+cch);
       if((cch==0 && uch==1)||(cch==1 && uch==2)||(cch==2 && uch==0)){
        System.out.println("CONGRATS YOU WIN");
       }
       else if(uch==cch){
        System.out.println("match draw");
       }
       else{
        System.out.println("computer wins");
       } */
    //exercise 3
Random random=new Random();
int n=random.nextInt(100)+1;
int guess;
int attemp=0;
System.out.println("guess a number between 1 to 100");
do{
  System.out.println("enter your number");
   guess=sc.nextInt();
   attemp ++;
   if (guess>n){
    System.out.println("bada h number chota choose karo");
   }
   else if(guess<n){
    System.out.println("chota h number bada choose karo");
   }
   else{
    System.out.println("CONGRAJULATION !! you guessed a right numbrer");
    System.out.println();
    System.out.println("total number of attemps to guess a number");
    System.out.println();
    System.out.println(attemp);
   }
}
while(guess!=n);
}
}        
            