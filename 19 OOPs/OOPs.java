
public class OOPs {
    public static void main(String arg[]){
        Pen p1 = new Pen(); //* created a pen object called p1 which is stored in HEAP memory */
        
        p1.setcolor("blue");
        System.out.println(p1.color);
        
        p1.setTip(5);
        System.out.println(p1.tip);
        
        p1.setcolor("Yellow");
        System.out.println(p1.color);
        
        //* we can change the value of any property by creating any function and using it or we can simply change the variable value */
        
        p1.color = "Orange";
        System.out.println(p1.color);

        // -------------------------------------------------------------------------------------------

        BankAccount myAcc = new BankAccount();
        myAcc.username = "shyam";
        myAcc.setPassword("1234646");

        // -----------------------------------------------------------------------------------------------

        Pen2 p2 = new Pen2(); //* created a pen object called p2 which is stored in HEAP memory */
        
        p2.setcolor("blue");
        System.out.println(p2.getColor());
        
        p2.setTip(5);
        System.out.println(p2.getTip());
        
        p2.setcolor("Yellow");
        System.out.println(p2.getColor());

        // -------------------------------------------------------------------------------------------------
        //* calling constructors */

        Student2 s1 = new Student2();
        s1.name = "ram";
        s1.roll = 456;
        s1.password = "abcd";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        Student2 s2 = new Student2("shyam");
        Student2 s3 = new Student2(153);

        //* calling Copy Constructor */
        Student2 s4 = new Student2(s1);
        s4.password = "xyz";

        // ---------------------------------------------------------------------------------------------
        // * using inheritance (concept of Base class and Derived Class)
        Fish shark = new Fish();
        shark.eat();

        // * Multi level inheritance
        Dog dobby = new Dog();
        dobby.eat();
        dobby.legs = 4;
        System.out.println(dobby.legs);

        // * Abstraction
        Horse h = new Horse();
        h.eat();
        h.walk();

        Chicken c = new Chicken();
        c.eat();
        c.walk();

        // * Constructor hierarchy for class & subclass
        Mustang myHorse = new Mustang();
        // Animal2 -> Horse -> Mustang

        // * Interfaces
        Queen Q = new Queen();
        Q.moves();

        // * Static keyword
        Student3 s5 = new Student3();
        s5.schoolName = "JMV";

        Student3 s6 = new Student3();
        System.out.println(s6.schoolName);

        Student3 s7 = new Student3();
        s7.schoolName = "ABC"; // todo :- yahan pe kuch to gadbad hai baad me dekhna hai ye

        // ----------------------------Question Practice------------------------------------
        // * Ques 1 :-
        Complex C = new Complex(4,5);
        Complex d = new Complex(9,4);
        Complex e = Complex.add(C,d);
        Complex f = Complex.diff(C,d);
        Complex g = Complex.product(C,d);
        e.printComplex();
        f.printComplex();
        g.printComplex();
        
    }
}

class BankAccount{
    public String username;
    private String password;
    public void setPassword(String pwd){
        password = pwd;
    }
}

class Pen{
    String color;
    int tip;

    void setcolor(String newColor){
        color = newColor;
    }
    void setTip(int newTip){
        tip = newTip;
    }
}

class Student{
    String name;
    int age;
    float percentage;

    void calcPercentage(int phy, int chem, int math){
        percentage = (phy + chem + math) / 3;
    }
}

class Pen2{
    private String color;
    private int tip;

    String getColor(){
        return this.color;
    }

    int getTip(){
        return this.tip;
    }

    void setcolor(String newColor){
        color = newColor;
    }

    void setTip(int newTip){
        tip = newTip;
    }
}

class Student2{
    String name;
    int roll;
    String password;
    int marks[];

    // * creating Constructors
    Student2(){
        marks = new int[3];
        System.out.println("constructor is called...");
    }
    Student2(String name){
        marks = new int[3];
        this.name = name;
    }
    Student2(int roll){
        marks = new int[3];
        this.roll = roll;
    }

    // * Copy Constructor (shallow copy constructor)
    // Student2(Student2 s1){
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.marks = s1.marks;
    // }

    // * Copy Constructor (deep copy constructor)
    Student2(Student2 s1){
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0; i<marks.length; i++){
            this.marks[i] =  s1.marks[i];
        }
    }

}

// ----------------------------------------------------------------------------------------------------------
//* Inheritance
// * Base Class
class Animal{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}

// * Derived Class / subclass
class Fish extends Animal{
    int fins;

    void swim(){
        System.out.println("swims in water");
    }
}

// * Multi Level Inheritance
class Mammal extends Animal{
    int legs;
}

class Dog extends Mammal{
    String breed;
}

// * Abstraction
abstract class Animal2{
    String color;

    Animal2(){ //* this constructor will create all the objects of the subclasses of class 'Animal2' having value of their color property as 'brown' untill their 'changecolor' function isn't called.(this constructor cannot be used to create new object of the class Animal2). So by this we can see that the work of any constructor is not just to initiate any object of that class but it can also work to initiate some of the properties for the object of its child class.
        color = "brown";
        System.out.println("animal constructor called");
    }
    void eat(){
        System.out.println("animal eats");
    }
    abstract void walk();
}

class Horse extends Animal2{
    Horse(){
        System.out.println("horse constructor called");
    }
    void changeColor(){
        color = "dark brown";
    }
    void walk(){
        System.out.println("walks on 4 legs");
    }
}

class Mustang extends Horse{
    Mustang(){
        System.out.println("mustang constructor called");
    }
}

class Chicken extends Animal2{
    void changeColor(){
        color = "yellow";
    }
    void walk(){
        System.out.println("walks on 2 legs");
    }
}

// * Interfaces
interface ChessPlayer{
    void moves();
}

class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right, diagonal (in all 4 directions)");
    }
}

class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right");
    }
}

class King implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right, diagonal (in all 4 directions) - 1 step");
    }
}

// * Multiple Inheritance by Interface
interface Herbivore{
    void eat();
}

interface Carnivore{
    void drink();
}

class Bear implements Herbivore, Carnivore{
    public void eat(){
        System.out.println("eats grass");
    }
    public void drink(){
        System.out.println("drinks water by toung");
    }
}

// * Static keyword
class Student3{
    static int returnPercentage(int math, int phy, int chem){
        return (math + phy + chem) / 3;
    }
    
    String name;
    int roll;

    static String schoolName;
    void setName(String name){
        this.name = name;
    }
    String getName(){
        return this.name;
    }
}

// -------------------------------------Question Practice------------------------------------------
// * Ques 1 :-
class Complex{
    int real;
    int imag;
    // declaring a constructer of Class Complex
    public Complex(int r, int i){
        real = r;
        imag = i;
    }
    public static Complex add(Complex a, Complex b){
        return new Complex((a.real+b.real), (a.imag+b.imag));
    }
    public static Complex diff(Complex a, Complex b){
        return new Complex((a.real-b.real), (a.imag-b.imag));
    }
    public static Complex product(Complex a, Complex b){
        return new Complex(((a.real*b.real)-(a.imag*b.imag)),((a.real*b.imag)+(a.imag*b.real)));
    }
    public void printComplex(){
        if(real == 0 && imag!=0){
            System.out.println(imag+"i");
        }
        else if(imag == 0 && real!=0){
            System.out.println(real);
        }
        else{
            System.out.println(real+"+"+imag+"i");
        }
    }
}



