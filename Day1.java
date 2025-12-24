package java_prec;

/*class Day1 {//calss creating
	//data hiden using encpsulation
	private double balance; //private variable 

	//variable only assing in this method
	public void setBalance(double balance) { //set method to set private variable
		this.balance = balance; //assing the value to class variable from the peramiter
	}
	
	//variable value showing in this method
	public double getBalance() { //show ing the values of the private avriable
		return balance;
	}
	public static void main(String[] args) {
		Day1 acc = new Day1(); //oblect creating
		acc.setBalance(5000); //method calling and passsing the value in pearamiter
		System.out.println(acc.getBalance());//method calling to show value
	}
}*/


//Example of Class
//class Day1 {
//	int id;
//	String name;
//	void study() {
//	    System.out.println("Student is studying");
//	}
//	public static void main(String args[]) {
//		//Object
//	    Day1 obj = new Day1();
//	    obj.study();
//	}
//}
//Class & Object
//-- A class is a blueprint, and an object is a real instance of that class.
//class Day1 {
// int id;
// String name;
//
// void display() {
//     System.out.println(id + " " + name);
// }
//
// public static void main(String[] args) {
// 	Day1 s1 = new Day1(); // object creation
//     s1.id = 101; assign value using obj
//     s1.name = "Rahul";
//     s1.display();
// }
//}


//Encapsulation
//-- Wrapping data + methods together and protecting data using private variables.
//class Day1 {//calss creating
//	//data hiden using encpsulation
//	private double balance; //private variable 
//
//	//variable only assing in this method
//	public void setBalance(double balance) { //set method to set private variable
//		this.balance = balance; //assing the value to class variable from the peramiter
//	}
//	
//	//variable value showing in this method
//	public double getBalance() { //show ing the values of the private avriable
//		return balance;
//	}
//	public static void main(String[] args) {
//		Day1 acc = new Day1(); //oblect creating
//		acc.setBalance(5000); //method calling and passsing the value in pearamiter
//		System.out.println(acc.getBalance());//method calling to show value
//	}
//}


//3. Inheritance
//One class acquires properties of another class.
//class Day1 {
//
//	//day 1 method
// void run() {
//     System.out.println("Vehicle is running");
// }
// //nestead class 
// class Bike {
//	 //nested class method
//     void speed() {
//         System.out.println("Bike speed is 80 km/h");
//     }
// }
//
// public static void main(String[] args) {
//     Day1 obj = new Day1(); //super calss object
//     Day1.Bike b = obj.new Bike(); //subclass object
//     obj.run();//super calss method
//     b.speed();//sub clas method
// }
//}


//Polymorphism
//        - Same method name, different behavior.
//class animal cretaed
//class Animal {//perent class
//	//method of animal class
// void sound() {
//     System.out.println("Animal makes a sound");
// }
//}
//creating child class dog thwt ectends the propetis of animal class
//class Dog extends Animal {//inheritance
//	//method overriding
// void sound() {
//     System.out.println("Dog barks");
// }
//}
//
//public class
//public class Day1 {
// public static void main(String[] args) {
//     Animal a = new Dog(); // polymorphism
//     a.sound();//it will call the dog class method
// }
//}


//Abstraction
//          -- Showing only essential details, hiding implementation.
//creating abstract class using "abstract" keyword
//abstract class Shape {
//	
// abstract void draw(); //creating abstract method
//}
//
//inheritance 
//class Circle extends Shape { //extends the propeties of draw class
//	//creating concriate method same name as in abstract class
// void draw() {
//     System.out.println("Drawing Circle");
// }
//}
//
//public class Day1 {
// public static void main(String[] args) {
//     Shape s = new Circle(); // abstraction + polymorphism
//     s.draw();//it will call the concret method of circle class
// }
//}

