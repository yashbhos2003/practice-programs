package string;

public class StringMethods {
    public static void main(String[] args) {
        String str="helloworld";
        String str2=str.replace('l', '0');
        System.out.println(str2);

        // The primary reason to use StringBuffer instead of String when performing multiple modifications (like replacing characters) is efficiency. Here’s a breakdown:

        // Why StringBuffer is Preferred for Modifications:
        // Immutability of String:

        // Strings in Java are immutable, meaning every time you modify a string (e.g., using replace()), a new string object is created.
        // For operations involving many changes, this creates a lot of temporary objects, consuming more memory and increasing overhead.
        // Mutability of StringBuffer:

        // StringBuffer is mutable, so you can modify its content (e.g., replace characters) without creating a new object.
        // It’s much faster for repeated modifications since it directly updates the underlying character array.
    }
}
