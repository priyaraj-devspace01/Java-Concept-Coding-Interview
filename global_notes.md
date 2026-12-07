# Methods and Types

### 1) System Defined Method

### 2) User Defined Method

### 3) Overloaded Methods

### 4) Overridden Methods

### 5) Static Method

- Associated with the class; only a single copy exists for all objects.
- Can be called using the class name.
- Can't access non-static variables/members or methods directly.
- Can access static members and static methods directly.
- Can't be overridden.

### When to declare a method as static

- Methods which don't modify the state of the object can be declared static.
- Utility methods which don't use any instance variable and compute only on arguments.
  - Example: factory design pattern.

```java
public class TemperatureConverter {
    // ✅ Good use of static: doesn't need any object state, just converts an input
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }
}

public class Thermostat {
    private double currentTemp; // Instance variable (state)

    // ❌ Should NOT be static: depends on a specific thermostat's currentTemp
    public void increaseTemp(double degrees) {
        this.currentTemp += degrees;
    }
}
```

## 6) Final Method

- Once declared final, it can't be overridden.
- **Why?** Once declared final, it can't be re-implemented by the child.

## 7) Abstract Method

## Varargs

Varargs (Variable Arguments) allow a method to accept zero or more arguments of a specified type without manually wrapping them in an array or writing multiple overloaded methods.

```java
public void printNumbers(int... numbers) {
    // Inside the method, 'numbers' is treated as an int[] array
    for (int num : numbers) {
        System.out.println(num);
    }
}

printNumbers();                // Zero arguments (passes an empty array: new int[0])
printNumbers(10);              // One argument
printNumbers(10, 20, 30, 40);  // Multiple arguments
printNumbers(new int[]{1, 2}); // An existing array
```

### Key Rules to Remember

1. **Only one varargs parameter per method.** `void test(int... a, String... b)` is a compiler error.
2. **Must be the last parameter.** If regular parameters exist alongside varargs, varargs comes last:
   - ✅ `void log(String prefix, int... codes)`
   - ❌ `void log(int... codes, String prefix)`
3. **Under the hood, it's just an array.** Java packs the passed arguments into an array of that type (`int[]`, `String[]`, etc.). You cannot overload with both `method(int... a)` and `method(int[] a)` — same signature after compilation.

---

# Mark -2) GC Management Partition

![alt text](image.png)

## How Object Aging Works

Every object has a small age counter stored in its header. It tracks how many Minor GC cycles the object has survived.

1. **Birth (Eden):** New objects are created in the Eden space.
2. **First Minor GC:** When Eden fills up, a Minor GC runs. Unreferenced objects are wiped out; survivors are copied into one of the two Survivor spaces (S0 or S1) with age 1.
3. **Ping-Ponging & Aging:** On the next Minor GC, live objects from Eden and the active Survivor space (say S0) are copied into the empty Survivor space (S1). Each survived copy increments the age by 1. Eden and S0 are then completely cleared.
4. **Promotion to Old Gen:** Once an object's age reaches the tenuring threshold, it is promoted to the Old (Tenured) Generation, where it is eventually cleaned by a Major GC.

## The Age Limit ("Bandwidth")

Controlled by the JVM flag `-XX:MaxTenuringThreshold`.

- **Default & hard maximum:** Default is `15` (G1, Parallel GC, etc.). The JVM reserves only 4 bits in the object header for age, so 15 is the hard maximum.
- **Lower values:** e.g. `-XX:MaxTenuringThreshold=8` promotes objects sooner, but too low can prematurely fill the Old Generation and cause frequent, slower Major GCs.

## When Objects Move Early (Before Age 15)

- **Survivor space pressure (dynamic aging):** If Survivor space fills past ~50%, the JVM lowers the age threshold for that cycle and promotes the oldest survivors early to prevent overflow.
- **Large objects:** If a new object is too big for Eden or Survivor spaces, the JVM skips the Young Generation and allocates it directly in the Old Generation.





------------------

# Strings


## String Creation using the string literal
String constant pool, interview answer
Definition - The String Constant Pool (SCP) is a special area that stores unique String literals, so identical literals share one object instead of being duplicated.
Location - Yes, it is inside the heap. Before Java 7 it sat in PermGen. Since Java 7 it has been in the main heap, so it is garbage collected.
Why it exists - Strings are immutable, so sharing is safe. It saves memory and makes == between identical literals work.
Literal vs new - "hi" reuses the pooled object. new String("hi") always creates a new heap object, and the pool entry also exists if the literal was not already there.
intern() - s.intern() returns the pooled reference. If the pool has no equal string, it adds s and returns it.
Compile-time constants - "a" + "b" is folded to "ab" at compile time and goes in the pool. A concatenation involving a non-final variable is built at runtime and is not pooled.

```java
String a = "hi";
String b = "hi";
String c = new String("hi");
a == b;            // true  (same pooled object)
a == c;            // false (c is a separate heap object)
a == c.intern();   // true
```
