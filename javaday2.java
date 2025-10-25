//class javaday2{
//  public static void main(String args[]){
//    int age =23;
//    String adult=(age>18)?"Yes,Adult":"No";
//    System.out.println(adult);
//  }
//}

//loop

//class javaday2{
//  public static void main(String arg[]){
//    for (int i=0;i<10;i++){
//      if(i==7)
//      break;
//      System.out.println(i);
//    }
//    
// }
//}
  
//class javaday2{
//  public static void main(String args[]){
//    for (int i=0;i<10;i++){
//      if (i==6 || i==3){
//        continue;
//      }
//      else{
//      System.out.println(i);
//      }
//    }
//  }
//}

//
//class javaday2{
//  public static void main(String args[]){
//    String[] cars={"BMW","Ford", "Toyota", "Porsche","Allion"};
//    int[] nums={12,3,56,75,43};
//    System.out.println(cars[0]);
//    cars[0]="Mazda";
//    
//    
//    for (int i=0;i<cars.length;i++){
//      System.out.println(cars[i]);
//    }
//  }
//} 
//    
    
//multi dimentional array nums.length indicates the no of rows..that why we used nums[i].length for columns

//class javaday2{
//  public static void main(String args[]){
//    int [][] nums={{1,2,3},{4,5,6}};
//    for (int i=0;i<nums.length;i++){
//      for (int j=0;j<nums[i].length;j++){
//        System.out.println(nums[i][j]);
//      }
//    }
//  }
//}


//Modulus of 3 or 5 skip
//class javaday2{
//  public static void main(String args[]){
//    for (int i=0;i<=18;i++){
//      if (i%3==0 ||i%5==0){
//        continue;
//      }
//        else{
//          System.out.println(i);
//        }
//      }
//    }
//  }
//    
//coutn->how many number
//class javaday2{
//  public static void main(String args[]){
//    int c=0;
//    for (int i=999;i>500; i=i-3){
//      c++;
//    }
//    System.out.println("Count="+c);
//  }
//}



        //Create pyramid and patterns
//1.half pyramid
//  *
//  **
//  ***
//  ****
//  *****

//class javaday2{
//  public static void main(String args[]){
//    int rows=5;
//    for (int i=1;i<=rows;i++){
//      for (int j=1;j<=i;j++){
//        System.out.print("*");
//      }
//      System.out.println();
//    }
//  }
//}


//  1
//  1 2
//  1 2 3
//  1 2 3 4
//  1 2 3 4 5
////
////class javaday2{
////  public static void main(String args[]){
////    int rows=5;
////    for (int i=1;i<=rows;i++){
////      for (int j=1;j<=i;j++){
////        System.out.print(j);
////      }
////      System.out.println();
////    }
////  }
////}

//
//  A
//  B B
//  C C C 
//  D D D D
//  E E E E E

//class javaday2{
//  public static void main(String args[]){
//    char i,j;
//    for (i='A';i<='E';i++){
//      for ( j='A';j<=i;j++){
//        System.out.print(i);
//        
//      }
//      System.out.println();
//    }
//  }
//}
//class javaday2{
//  public static void main(String args[]){
//    char i,j;
//    for (i='A';i<='E';i++){
//      for ( j='A';j<=i;j++){
//        System.out.print(j);
//        
//      }
//      System.out.println();
//    }
//  }
//}


//  *****
//  ****
//  ***
//  **
//  *
  
//class javaday2{
//  public static void main(String args[]){
//    int i,j;
//    for (i=5;i>=1;i--){
//      for (j=1;j<=i;j++){
//        System.out.print("*");
//      }
//      System.out.println();
//    }
//  }
//}


//nura page  27 unfinished


//1 2 3 4 5
//1 2 3 4 
//1 2 3 
//1 2
//1


//class javaday2{
//  public static void main(String args[]){
//    int i ,j;
//    for (i=5; i>=1;i--){
//      for (j=1;j<=i;j++){
//        System.out.print(j);
//      }
//      System.out.println();
//    }
//  }
//}


//full pyramid

//    * 
//   *** 
//  ***** 
// ******* 
//********* 



//class javaday2{
//  public static void main(String args[]){
//    int row=5;
//    for (int i=1;i<=row ;i++){
//      for (int j=1;j<=row-i;j++){
//        System.out.print(" ");
//      }
//      for (int k=1;k<=(2*i-1);k++){
//        System.out.print("*");
//      }
//      System.out.println();
//    }
//  }
//}


//********* 
// ******* 
//  ***** 
//   *** 
//    * 
//
//class javaday2{
//  public static void main(String args[]){
//    int row=5;
//    for (int i=row;i>=1 ;i--){
//      for (int j=1;j<=row-i;j++){
//        System.out.print(" ");
//      }
//      for (int k=1;k<=(2*i-1);k++){
//        System.out.print("*");
//      }
//      System.out.println();
//    }
//  }
//}








