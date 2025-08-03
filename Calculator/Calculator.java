import java.util.Scanner; 
 
class Calc { 
  public float Addition(float n1,float n2) 
  { 
    return n1+n2; 
  } 
 
  public float Substraction(float n1,float n2)//Here n1>n2 
  { 
    return n1-n2; 
  } 
 
  public float Multiplication(float n1,float n2) 
  { 
    return n1*n2; 
  } 
 
  public float Division(float n1,float n2) 
  {     try     {        
      if((int)n2==0) 
      throw new ArithmeticException(); 
 
    } 
    catch(ArithmeticException e) 
    { 
      System.out.println("Pls enter valid number,cannot divide by zero"); 
    } 
 
    return (int)n1/(int)n2; 
  } 
} 
 
public class Calculator { 
    public static void main(String[] args) 
    { 
        
        System.out.println("Enter First Number:");         
        Scanner sc1 = new Scanner(System.in); 
        float n1 = sc1.nextFloat();  
        
        System.out.println("Enter Second Number: ");         
        Scanner sc2 = new Scanner(System.in); 
        float n2 = sc2.nextFloat(); 
 
        System.out.println 
        (""" 
        Enter '+' for Addition 
        Enter '-' for Substraction 
        Enter '*' for Multiplication 
        Enter '/' for Division 
        """); 
 
        Scanner sc3 = new Scanner(System.in); 
        char op = sc3.next().charAt(0); 
 
        Calc obj = new Calc(); 
 
        switch(op) 
        { 
          case '+' -> System.out.println("Ans = " + obj.Addition(n1,n2));           
          case '-' -> System.out.println("Ans = " + obj.Substraction(n1, n2)); 
          case '*' -> System.out.println("Ans = " + obj.Multiplication(n1, n2)); 
          case '/' -> System.out.println("Ans = " + obj.Division(n1, n2));           
          default -> System.out.println("Pls enter valid operator"); 
        } 
    } 
} 
