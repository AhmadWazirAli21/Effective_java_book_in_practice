
// Utility classes
// in this item with implement a utility class and make it anti reflective 
// utility class is a class that we cant make an instance from ,  having static factory methods inside it and we can not extend it

package com.ahmadwazirali.effectivejava;

public class Item04 {
    static class UtilityClass {
        private UtilityClass () {
            throw new AssertionError("Utility class should not be instantiated");
        }
        public static void utilityMethod () {
            System.out.println("This is a utility method");
        }
    }
    public static void main (String [] args) {
       // UtilityClass.utilityMethod();
        // now the following code will throw an exception because we have made the constructor private and we have thrown an exception from it to prevent reflection attacks.
        try{
            java.lang.reflect.Constructor<UtilityClass> constructor = UtilityClass.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            System.out.println(constructor.newInstance()); // this will throw an exception because we have thrown an exception from the constructor to prevent reflection attacks.
        }catch (Exception e ) {
            e.printStackTrace();
        }
    }
}
