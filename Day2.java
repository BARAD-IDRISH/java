package java_prec;
import java.io.*;
import java.util.Scanner;

//Flow Control

//public class Day2 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner sc=new Scanner(System.in);//Using scanner for input
//		System.out.print("enter number : ");
//		int no=sc.nextInt();//tacking usre input
//		
//		if(no%2==0)//chaking the condition for even odd no
//		{
//			//true
//			System.out.println(no+" : is even");
//		}
//		else
//		{
//			//false
//			System.out.println(no+" : is odd");
//		}
//
//	}
//
//}

//public class Day2 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		for(int i=1;i<=5;i++)
//		{
//			System.out.print(i);
//		}
//
//	}
//
//}

//public class Day2 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner sc=new Scanner(System.in);//Using scanner for input
//		System.out.print("enter number : ");
//		int no=sc.nextInt();
//		if(no>0)
//		{
//				//true
//			System.out.println("positive");
//		}
//		else
//		{
//				//false
//			System.out.println("nagitive");
//		}
//
//	}
//
//}

//public class Day2 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner sc=new Scanner(System.in);
//		int ch=sc.nextInt();
//		
//		int day = 4;
//		String dayName;
//
//		switch (day) {
//		    case 1:
//		        dayName = "Monday";
//		        break;
//		    case 2:
//		        dayName = "Tuesday";
//		        break;
//		    case 3:
//		        dayName = "Wednesday";
//		        break;
//		    case 4:
//		        dayName = "Thursday";
//		        break;
//		    case 5:
//		        dayName = "Friday";
//		        break;
//		    default:
//		        dayName = "Unknown";
//		        break;
//		}
//		System.out.println("The day is " + dayName); // Output: The day is Thursday
//
//	}
//
//}


//public class Day2 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner sc=new Scanner(System.in);
//		int n1=sc.nextInt();
//		int n2=sc.nextInt();
//		String ch=sc.next();
//		
//		switch(ch)
//		{
//			case "+":
//				System.out.println("Add"+n1+n2);
//				break;
//			case "-":
//				System.out.println("Sub"+n1+n2);
//				break;
//			case "*":
//				System.out.println("Mul"+n1*n2);
//				break;
//			case "/":
//				System.out.println("Div"+n1/n2);
//				break;
//}
//		
//
//	}
//
//}

//public class Day2 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner sc=new Scanner(System.in);
//		int n1=sc.nextInt();
//		for(int i=1;i<=50;i++)
//		{
//			if(n1%2==0)
//			{
//				System.out.print(i);
//			}
//		}
//
//	}


//public class Day2
//{
//	public static void main(String args[])
//	{
//		Scanner sc=new Scanner(System.in);
//		int n=sc.nextInt();
//		int i=1;
//		while(i<n)
//		{
//			System.out.print(i);
//			i++;
//		}

//	}
//}

//public class Day2
//{
//	public static void main(String args[])
//	{
//		
//		int i=1;
//		do
//		{
//			System.out.print(i);
//			i++;
//		}while(i<10);
//	}
//}


//public class Day2 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		
//		for(int i=1;i<10;i++) {
//		if(i%2==0)//chaking the condition for even odd no
//		{
//			//true
//			continue;
//		}
//		else
//		{
//			//false
//			System.out.println(i+" : is odd");
//		}
//		}
//
//	}
//
//}


//public class Day2 {
//	
//	int sum(int no1,int no2)
//	{
//		int ans = no1+no2;
//		return ans;
//	}
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		
//		Day2 obj=new Day2();
//		System.out.println(obj.sum(10, 30));
//
//	}
//
//}

//public class Day2 {
//	
//	int sqrt(int no1)
//	{
//		int sqrt = no1*no1;
//		return sqrt;
//	}
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		
//		Day2 obj=new Day2();
//		System.out.println(obj.sqrt(5));
//
//	}
//
//}


//public class Day2
//{
//	public static void main(String args[])
//	{
//		Scanner sc=new Scanner(System.in);
//		System.out.print("Enter mark : ");
//		float mark=sc.nextFloat();
//		
//		if(mark>=50 && mark <59)
//		{
//			System.out.println("d");
//		}
//		else if(mark>=60 && mark<69)
//		{
//			System.out.println("c");
//		}
//		else if(mark>=70 && mark<79)
//		{
//			System.out.println("b");
//		}
//		else if(mark>=80 && mark<89)
//		{
//			System.out.println("a");
//		}
//		else if(mark>=90 && mark<=100)
//		{
//			System.out.println("a+");
//		}
//		else
//		{
//			System.out.println("fail");
//		}
//	}
//}

//public class Day2
//{
//	public static void main(String args[])
//	{
//		String[] fruits = {"Idrish", "Dhulo", "Omik"};
//
//		for (String fruit : fruits) {
//		    System.out.println(fruit);
//		}
//	}

//}
