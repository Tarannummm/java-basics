import java.util.Scanner;
public class loop{
  
  public static void main(String [] args)
  {
    int max_val=0;
    Scanner sc =new Scanner(System.in);
    for (int i=1; i<6; i++){
       System.out.println("Enter the number:");
      int num= sc.nextInt();
      
      if(i==1){
        max_val=num;
      }
      else{
        if(num>max_val){
        max_val=num;
      
     }
  }
      System.out.println(max_val+ "is the max value");
}
  }
}