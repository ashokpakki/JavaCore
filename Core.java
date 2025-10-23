class Core {
    static int staticVar = 10; // Stored in Method Area
    int instanceVar;           // Stored in Heap

    public static void main(String[] args) {
        int localVar = 5; // Stored in Stack
        JVMExample obj = new JVMExample();
        obj.instanceVar = 20;

        System.out.println("Static: " + staticVar);
        System.out.println("Instance: " + obj.instanceVar);
        System.out.println("Local: " + localVar);
    }
}
//Memory

public class StackMemory {
    public static void main(String[] args) {
        int x = 10;          // Stored in stack
        int y = 20;          // Stored in stack
        int sum = add(x, y); // Stack frame for add() created
        System.out.println(sum);
    }

    static int add(int a, int b) {
        int result = a + b; // Local variable in stack frame of add()
        return result;
    }
}

public class HeapMemory {
    public static void main(String[] args) {
        Person p1 = new Person("Ashok"); // Object stored in heap, reference in stack
        Person p2 = p1;                  // Another reference pointing to same object
        p1 = null;                        // Object still exists in heap (p2 points to it)
        // Object will only be eligible for GC when all references are null
    }
}

class Person {
    String name;
    Person(String name) {
        this.name = name;
    }
}

class People {
    static int count;   // Stored in Method Area
    String name;        // Stored in Heap (inside object)
    
    void greet() {      // Method bytecode stored in Method Area
        System.out.println("Hello " + name);
    }
}

// Method Area in Java

// What it is:
// A part of memory inside the JVM where class-level information is stored.

// What goes there:

// Static variables (static int count;)

// Method code (bytecode for methods)

// Class metadata (like class name, parent class info, constant pool)

// Lifetime:
// Exists as long as the JVM is running.


class Test {
    // declares that this method might throw Exception
    static void checkAge(int age) throws Exception {
        if(age < 18) {
            // actually throws an Exception object
            throw new Exception("Age must be 18 or older");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(16); // calling method that declares throws
        } catch(Exception e) {
            System.out.println(e);       // prints exception object
            System.out.println(e.getMessage()); // prints message only
            e.printStackTrace();         // prints detailed stack trace
        }
    }
}
