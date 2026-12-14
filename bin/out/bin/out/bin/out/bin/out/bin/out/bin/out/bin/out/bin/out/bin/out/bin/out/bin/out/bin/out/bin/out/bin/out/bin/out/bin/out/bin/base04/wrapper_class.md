# Java Wrapper Classes — Complete Notes

## 1. What Are Wrapper Classes?

Wrapper classes are predefined Java classes that represent primitive data types as objects.

Java has 8 primitive data types and 8 corresponding wrapper classes.

| Primitive | Wrapper Class |
|---|---|
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `float` | `Float` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

Example:

```java
int a = 10;                       // Primitive
Integer b = Integer.valueOf(a);  // Wrapper object
```

**Remember:** A primitive holds a value directly, whereas a wrapper represents that value through an object.

---

## 2. Why Do We Need Wrapper Classes?

### A. Collections require objects

Java collections work with reference types, not primitive types.

```java
ArrayList<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
```

Invalid:

```java
ArrayList<int> numbers; // Compilation error
```

### B. Convert strings into primitive values

```java
String value = "100";

int number = Integer.parseInt(value);
```

### C. Represent absence of a value

```java
Integer age = null;
```

Primitive variables cannot store `null`.

### D. Provide utility methods

```java
Integer.max(10, 20);
Integer.min(10, 20);
Integer.compare(10, 20);
```

---

## 3. Primitive vs Wrapper Classes

| Feature | Primitive | Wrapper |
|---|---|---|
| Type | Basic data type | Object/reference type |
| Stores null | No | Yes |
| Used in collections | No | Yes |
| Utility methods | No | Yes |
| Memory overhead | Generally lower | Generally higher |
| Supports generics | No | Yes |
| Can be autoboxed | Yes | N/A |

---

## 4. Autoboxing

Autoboxing is the automatic conversion of a primitive value into its corresponding wrapper object.

Example:

```java
int a = 10;

Integer obj = a;
```

Conceptually, the compiler performs:

```java
Integer obj = Integer.valueOf(a);
```

Another example:

```java
double price = 99.5;

Double obj = price;
```

**Primitive → Wrapper = Autoboxing**

---

## 5. Unboxing

Unboxing is the automatic conversion of a wrapper object into its corresponding primitive value.

Example:

```java
Integer obj = 20;

int a = obj;
```

Conceptually:

```java
int a = obj.intValue();
```

Another example:

```java
Double obj = 25.5;

double value = obj;
```

**Wrapper → Primitive = Unboxing**

### Quick comparison

| Operation | Conversion |
|---|---|
| Autoboxing | `int` → `Integer` |
| Unboxing | `Integer` → `int` |

---

## 6. Important Wrapper Class Methods

### Integer methods

| Method | Purpose | Return type |
|---|---|---|
| `Integer.parseInt("123")` | String to int | `int` |
| `Integer.valueOf("123")` | String to Integer | `Integer` |
| `Integer.valueOf(123)` | int to Integer | `Integer` |
| `obj.intValue()` | Integer to int | `int` |
| `obj.toString()` | Integer to String | `String` |
| `Integer.max(a,b)` | Returns maximum | `int` |
| `Integer.min(a,b)` | Returns minimum | `int` |
| `Integer.sum(a,b)` | Adds values | `int` |
| `Integer.compare(a,b)` | Compares values | `int` |
| `Integer.toBinaryString(a)` | Converts to binary representation | `String` |

Example:

```java
String s = "123";

int a = Integer.parseInt(s);

Integer b = Integer.valueOf(s);

System.out.println(a);
System.out.println(b);
```

Output:

```text
123
123
```

### Important difference

```java
Integer.parseInt("123");  // Returns primitive int

Integer.valueOf("123");   // Returns Integer object
```

---

## 7. Integer Cache — Very Important

Java maintains a cache of commonly used Integer objects.

The guaranteed cache range is:

```text
-128 to 127
```

Example:

```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b);
```

Output:

```text
true
```

Why?

Both references can point to the same cached Integer object.

Now consider:

```java
Integer x = 200;
Integer y = 200;

System.out.println(x == y);
```

Typically:

```text
false
```

Why?

Values outside the guaranteed cache range are not guaranteed to reuse the same object.

### Important

Never depend on `==` for comparing wrapper values.

Use:

```java
System.out.println(x.equals(y)); // true
```

**Interview point:** The Integer cache makes certain wrapper object comparisons appear equal using `==`, but that is reference equality, not value equality.

---

## 8. == vs equals()

For objects:

- `==` compares references (object identity).
- `.equals()` compares logical equality as defined by the class.

Example:

```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b);
System.out.println(a.equals(b));
```

Output:

```text
true
true
```

Another example:

```java
Integer a = 200;
Integer b = 200;

System.out.println(a == b);
System.out.println(a.equals(b));
```

Typical output:

```text
false
true
```

| Operator | What it checks |
|---|---|
| `==` | Same object/reference |
| `.equals()` | Equal values |

**Best practice:** Use `.equals()` when comparing wrapper values.

---

## 9. NullPointerException During Unboxing

Wrapper objects can contain `null`, but primitives cannot.

Example:

```java
Integer a = null;

int b = a; // NullPointerException
```

Why?

Java tries to perform:

```java
int b = a.intValue();
```

But `a` does not reference an object.

Therefore, unboxing fails.

### Safe approach

```java
Integer a = null;

if (a != null) {
    int b = a;
}
```

**Rule:** Always check a potentially null wrapper before unboxing it.

---

## 10. Wrapper Classes and Collections

Collections cannot directly store primitives.

Example:

```java
ArrayList<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);
```

What happens internally?

```java
numbers.add(Integer.valueOf(10));
```

Java automatically performs autoboxing.

When retrieving:

```java
int value = numbers.get(0);
```

Java automatically performs unboxing.

Conceptually:

```java
int value = numbers.get(0).intValue();
```

---

## 11. String Conversion Using Wrapper Classes

### String to primitive

```java
String value = "500";

int number = Integer.parseInt(value);
```

### String to wrapper

```java
String value = "500";

Integer number = Integer.valueOf(value);
```

### Primitive to String

```java
int number = 500;

String value = Integer.toString(number);
```

### Wrapper to primitive

```java
Integer obj = 500;

int number = obj.intValue();
```

### Invalid conversion

```java
String value = "hello";

int number = Integer.parseInt(value);
```

This throws:

```text
NumberFormatException
```

---

## 12. Other Wrapper Class Utility Methods

### Character

```java
Character.isDigit('5');
Character.isLetter('A');
Character.isUpperCase('A');
Character.isLowerCase('a');
Character.toUpperCase('a');
Character.toLowerCase('A');
```

### Boolean

```java
Boolean.parseBoolean("true");
Boolean.valueOf("false");
```

### Double

```java
Double.parseDouble("12.5");
Double.isNaN(0.0 / 0.0);
Double.isInfinite(1.0 / 0.0);
```

### Long

```java
Long.parseLong("123456789");
Long.valueOf("123456789");
```

---

## 13. Wrapper Objects Are Immutable

Wrapper classes are immutable.

Once a wrapper object is created, its represented value cannot be changed.

Example:

```java
Integer a = 10;

a = 20;
```

This does not modify the original Integer object.

Instead:

1. `a` initially references an Integer representing 10.
2. A new Integer value representing 20 is assigned.
3. `a` now references the new value.

Conceptually:

```text
Initially:
a → Integer(10)

After assignment:
a → Integer(20)
```

The original object remains unchanged.

**Interview point:** Wrapper classes are immutable, so they are safe to share as immutable values.

---

## 14. Wrapper Classes and Memory

Primitive:

```java
int a = 10;
```

Wrapper:

```java
Integer b = 10;
```

General distinction:

- Primitive variables store primitive values directly.
- Wrapper variables store references to objects.
- Wrapper objects have object-related memory overhead.
- Wrapper objects can be reused through caching in certain cases.

Do not assume every wrapper assignment always creates a new object. Caching and compiler optimizations can affect allocation.

---

## 15. Common Interview Questions

### Q1. Why do we need wrapper classes?

To represent primitive values as objects, especially for collections, generics, nullable values and utility operations.

### Q2. What is autoboxing?

Automatic conversion from primitive to corresponding wrapper object.

### Q3. What is unboxing?

Automatic conversion from wrapper object to corresponding primitive.

### Q4. Difference between parseInt() and valueOf()?

`parseInt()` returns primitive `int`, whereas `valueOf()` returns an `Integer` object.

### Q5. What is Integer caching?

Java guarantees caching of Integer values from -128 to 127, allowing reuse of wrapper instances.

### Q6. Why should we use equals() instead of ==?

Because `==` checks reference identity, while `.equals()` checks logical value equality.

### Q7. What happens when we unbox null?

A `NullPointerException` occurs.

### Q8. Are wrapper classes mutable?

No. All eight wrapper classes are immutable.

### Q9. Can collections store primitive data types?

No. They use wrapper classes instead.

### Q10. Can wrapper objects be null?

Yes. Primitive types cannot be null.

---

## 16. Common Mistakes to Avoid

```java
Integer a = null;
int b = a;                // NullPointerException

Integer x = 200;
Integer y = 200;
x == y;                   // Do not rely on this

ArrayList<int> list;      // Compilation error

Integer.parseInt("abc");  // NumberFormatException
```

---

## 17. Quick Revision Cheat Sheet

| Concept | Remember |
|---|---|
| Wrapper class | Primitive represented as an object |
| Number of wrappers | 8 |
| Autoboxing | Primitive → Wrapper |
| Unboxing | Wrapper → Primitive |
| `parseInt()` | String → primitive int |
| `valueOf()` | Value/String → Integer |
| `intValue()` | Integer → primitive int |
| Integer cache | Guaranteed -128 to 127 |
| `==` | Reference identity |
| `.equals()` | Logical value equality |
| Null unboxing | NullPointerException |
| Wrapper mutability | Immutable |
| Collections | Require wrapper types, not primitives |

---

## 18. Practical Exercises

1. Create all 8 wrapper objects from their corresponding primitives.
2. Convert `"12345"` into an `int` using `parseInt()`.
3. Convert `"12345"` into an `Integer` using `valueOf()`.
4. Demonstrate autoboxing and unboxing.
5. Compare two Integer objects containing 100 and 200 using `==` and `.equals()`.
6. Demonstrate Integer caching.
7. Demonstrate NullPointerException during unboxing.
8. Create an `ArrayList<Integer>` and perform addition.
9. Use Character methods to check whether a character is a digit or alphabet.
10. Demonstrate why wrapper objects are immutable.

**Final takeaway:** Wrapper classes bridge Java's primitive type system and its object-oriented features, making primitive values usable in collections, generics and APIs that require objects.


```code
Integer.compare() compares two integer values and returns an int indicating their ordering.
Syntax
Integer.compare(a, b);


Condition	Return value	Meaning
a < b	Negative (-1)	First is smaller
a == b	0	Both are equal
a > b	Positive (1)	First is greater