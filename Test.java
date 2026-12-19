// package JavaPractice;
//This tells Java that your Test class belongs to the JavaPractice package.
//Therefore, the fully qualified name of your class is:
//JavaPractice.Test
public class Test {
    public static void main(String[] args) {
        System.out.println("Hello Java!");
    }
}

// - Backend Practise is your project folder.
// - JavaPractice is a package folder.
// - Test.java is your Java source file.
// - Test.class is the compiled Java bytecode.

//A. Compile your Java file
//javac .\JavaPractice\Test.java


// What happens?
// 1. javac is the Java compiler.
// 2. It reads your Test.java source code.
// 3. It checks for compilation errors.
// 4. It converts your Java code into bytecode.
// 5. It generates Test.class

// B. Run your Java program
// java JavaPractice.Test


// What happens?
// 1. java starts the JVM (Java Virtual Machine).
// 2. JVM looks for the JavaPractice.Test class.
// 3. It loads the compiled bytecode.
// 4. It searches for the main() method.
// 5. Execution starts from main().
// 6. You get the output:
