

// There is to ways to creare a singleton class in java
// The two ways depends on making the constructor private and exporting a public member

package com.ahmadwazirali.effectivejava;


public class Item03 {
 
// first approach is to export a public static final field that references the single instance
    static class FirstApproach {
        private static boolean isCreated = false; // to protection against reflection attacks is to throw an exception from the constructor if an instance already exists
        public static final FirstApproach INSTANCE = new FirstApproach();

        private FirstApproach () {
            if (isCreated) {
                 throw new RuntimeException("Reflection is not allowed to create an instance of this singleton class");
            }
            isCreated = true;
            
        }

        // to protection against serialization attacks is to implement the readResolve method, which returns the singleton instance, instead of creating a new instance during deserialization.
        public Object readResolve() { return INSTANCE; }
        @Override 
        
        protected Object clone () throws CloneNotSupportedException {
            throw new CloneNotSupportedException("Cloning of this singleton class is not allowed");
        }
      
    }


    // second approach is to export a public static factory method that retutns the singleton instance
    static class SecondApproach {
        private static boolean isCreated = false;
        private static final SecondApproach INSTANCE = new SecondApproach();
        private SecondApproach () {
            if (isCreated) {
                throw new RuntimeException("Reflection is not allowed to create an instance of this singleton class");
            }
            isCreated = true;
        }

        public static SecondApproach getInstance () { return INSTANCE; }
         // to protection against serialization attacks is to implement the readResolve method, which returns the singleton instance, instead of creating a new instance during deserialization.
        public Object readResolve() { return INSTANCE; }

        @Override 
        protected Object clone () throws CloneNotSupportedException {
            throw new CloneNotSupportedException("Cloning of this singleton class is not allowed");
        }
        // Other code ..
    }

    // third way to create a ssingleton class is to use enum type as singleton. This approach is functionally equivalent to the public field approach, except that it is more concise, provides an ironclad guarantee against multiple instantiation, and provides an implicit serializable implementation. It also provides an ironclad guarantee against multiple instantiation, even in the face of sophisticated serialization or reflection attacks.
    enum ThirdApproach {
        INSTANCE;
        // Other code ..
    }
    public static void main(String[] args) {
    // But the issue with the first two approaches is that they are not resistant to reflection attacks, which can be used to create multiple instances of the singleton class. The third approach, using an enum type, is resistant to reflection attacks and is therefore the recommended way to create a singleton class in Java.
    // let you show how is that 
    try {
        java.lang.reflect.Constructor <Item03.FirstApproach> constructor = Item03.FirstApproach.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        Item03.FirstApproach instance1 = constructor.newInstance();
        Item03.FirstApproach instance2 = constructor.newInstance();
        // lets now compare the two instances to make sure that we did break the singleton property
        System.out.println(instance1 == instance2); // this will print false if we do not throw an exception inside the consturctor, which means that we have created two different instances of the singleton class, which is a violation of the singleton property.

    }catch (Exception e ) {
        System.out.println(e.getMessage());
    }
    // to protection against reflection attacks is to throw an exception from the constructor if an instance already exists, or to use an enum type as a singleton, which is resistant to reflection attacks.
    // to protection against serialization attacks is to implement the readResolve method, which returns the singleton instance, instead of creating a new instance during deserialization.
    // to protection against clone attacks is to override the clone method and throw an exception from it, or to use an enum type as a singleton, which is resistant to clone attacks.
    // finally the best way to create a singleton class in java is to use an enum type as a singleton, which is resistant to reflection attacks, serialization attacks, and clone attacks, and provides an implicit serializable implementation.
    }

   
    
}



