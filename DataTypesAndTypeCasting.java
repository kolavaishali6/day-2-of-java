public class DataTypesAndTypeCasting {
public static void main(String[] args) {
    //variables and datatypes
    int age = 19;
    double salary = 25000.75;
    char grade = 'A';
    boolean isStudent = true;
    String name = "vaishali";
    System.out.println("Name:" + name);
    System.out.println("Age:" + age);
    System.out.println("Salary:" + salary);
    System.out.println("Grade:" + grade);
    System.out.println("Student:" + isStudent);
    //implicit type casting
    int num1 = 100;
    double num2 = num1;
    System.out.println("\nImplicit type casting:");
    System.out.println(num1);
    System.out.println(num2);
    //Explicit type casting
    double price = 99.99;
    int roundPrice = (int) price;
    System.out.println("\nExplicit type casting");
    System.out.println(price);
    System.out.println(roundPrice);
}
}




