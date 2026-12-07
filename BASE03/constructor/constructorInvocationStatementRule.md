# Java Constructor Chaining – Interview Notes

## 1. What is a Constructor?

A constructor is a special member of a class used to initialize an object.

- Constructor name must match the class name.
- It has no return type, not even `void`.
- It executes when an object is created using `new`.
- Constructors are not inherited or overridden.
- Constructors can be overloaded.

## 2. What is Constructor Chaining?

Constructor chaining means calling one constructor from another constructor.

Java provides two ways:

| Keyword | Purpose |
|---|---|
| `this()` | Calls another constructor of the same class |
| `super()` | Calls the immediate parent class constructor |

## 3. Understanding `this()`

`this()` calls another constructor within the same class.

```java
class Employee {

    Employee() {
        this("Priyaraj");
        System.out.println("Default constructor");
    }

    Employee(String name) {
        System.out.println("Name: " + name);
    }
}
```

Output:

```text
Name: Priyaraj
Default constructor
```

**Remember:**
- `this()` is used for constructor reuse.
- It avoids duplicating initialization logic.
- It must be the first statement in the constructor.
- It cannot call itself recursively, directly or indirectly.

## 4. Understanding `super()`

`super()` invokes the immediate parent class constructor.

```java
class Person {

    Person() {
        System.out.println("Parent constructor");
    }
}

class Employee extends Person {

    Employee() {
        super();
        System.out.println("Child constructor");
    }
}
```

Output:

```text
Parent constructor
Child constructor
```

**Remember:**
- `super()` invokes the parent constructor.
- It can invoke a parameterized parent constructor.
- It must be the first statement in the constructor under the traditional constructor-body rules.
- Constructors are not inherited, but parent constructors execute as part of child-object initialization.

## 5. Is `super()` Automatically Added?

Yes, when a constructor does not explicitly invoke another constructor using `this()` or `super()`, Java implicitly inserts `super()`.

Example:

```java
class Parent {
    Parent() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child");
    }
}
```

Conceptually, Java treats it as:

```java
Child() {
    super();
    System.out.println("Child");
}
```

Output:

```text
Parent
Child
```

**Important:** This implicit call works only if the immediate parent has an accessible no-argument constructor.

If the parent has only parameterized constructors, the child must explicitly invoke an appropriate constructor using `super(arguments)`.

## 6. Why Must `this()` and `super()` Be First?

The purpose is to maintain a predictable constructor initialization sequence.

- `super()` initializes the parent portion before the child constructor continues.
- `this()` delegates initialization to another constructor of the same class before the current constructor continues.

Example:

```java
class Parent {
    Parent() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    Child() {
        this(10);
        System.out.println("Child default");
    }

    Child(int age) {
        super();
        System.out.println("Child parameterized");
    }
}
```

Output:

```text
Parent
Child parameterized
Child default
```

**Execution principle:** The calling constructor pauses until the called constructor finishes, then resumes execution.

## 7. Can We Use Both `this()` and `super()` in One Constructor?

No.

Both are constructor invocation statements and cannot explicitly appear together in the same constructor.

Invalid:

```java
Child() {
    this(10);
    super(); // Compilation error
}
```

However, both can execute through different constructors in a constructor chain.

Example:

```java
class Parent {
    Parent() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    Child() {
        this(10);
    }

    Child(int age) {
        super();
        System.out.println("Child");
    }
}
```

Output:

```text
Parent
Child
```

## 8. What Happens If Neither Is Declared?

Java implicitly inserts `super()`.

```java
class Employee {

    Employee() {
        System.out.println("Employee");
    }
}
```

Every Java class except `Object` ultimately extends another class.

If no parent is explicitly specified, Java implicitly extends `Object`.

Therefore, the constructor eventually invokes the `Object` constructor.

## 9. Constructor Chaining with Abstract Classes

An abstract class can have constructors.

```java
abstract class Person {

    Person() {
        System.out.println("Abstract parent constructor");
    }
}

class Employee extends Person {

    Employee() {
        super();
        System.out.println("Child constructor");
    }
}
```

Output:

```text
Abstract parent constructor
Child constructor
```

**Remember:**
- Abstract classes cannot be instantiated directly.
- Their constructors execute when subclass objects are created.
- Child classes do not need to override or implement parent constructors.
- Constructors cannot be abstract because constructors cannot be overridden.

## 10. Constructor Execution Order

Consider:

```java
class Parent {

    Parent(int age) {
        this("Ajaya");
        System.out.println("Parent age constructor");
    }

    Parent(String name) {
        System.out.println("Parent name constructor");
    }
}

class Child extends Parent {

    Child(int age, String name) {
        this(age);
        System.out.println("Child two-parameter constructor");
    }

    Child(int age) {
        super(age);
        System.out.println("Child one-parameter constructor");
    }
}
```

Invocation:

```java
new Child(10, "Ajaya");
```

Execution order:

1. `Child(int age, String name)` starts.
2. Calls `this(age)`.
3. `Child(int age)` starts.
4. Calls `super(age)`.
5. `Parent(int age)` starts.
6. Calls `this("Ajaya")`.
7. `Parent(String name)` executes.
8. `Parent(int age)` resumes.
9. `Child(int age)` resumes.
10. `Child(int age, String name)` resumes.

**Key concept:** Constructor execution follows a call-and-return sequence.

## 11. Interview Quick Revision

| Interview question | Answer |
|---|---|
| Can constructors be inherited? | No |
| Can constructors be overridden? | No |
| Can constructors be overloaded? | Yes |
| Can an abstract class have a constructor? | Yes |
| Can a constructor be abstract? | No |
| What does `this()` do? | Calls another constructor in the same class |
| What does `super()` do? | Calls the immediate parent constructor |
| Is `super()` automatically inserted? | Yes, when there is no explicit constructor invocation |
| Can `this()` and `super()` coexist in one constructor? | No |
| Can both execute in a constructor chain? | Yes |
| What if the parent has only parameterized constructors? | Child must explicitly call an appropriate parent constructor |
| Can we use `this()` inside a static method? | No |
| Can we call a constructor like a normal method? | No |
| Does every Java class ultimately extend `Object`? | Yes |

## 12. Important Advanced Note – Java 25+

Traditionally, `super()` and `this()` had to be the first statement in a constructor.

Java 25 finalized flexible constructor bodies (JEP 513).

- Certain statements can execute before an explicit `super()` call.
- Those statements are subject to restrictions and cannot access the object under construction prematurely.
- `this()` must still be the first statement.

For conventional Java interviews and Java 17/21 code, understand and follow the traditional first-statement rule.

---

## Final Things to Remember

1. `this()` = Same class constructor.
2. `super()` = Immediate parent constructor.
3. Parent initialization precedes child constructor execution.
4. Java implicitly inserts `super()` when no explicit constructor invocation exists.
5. `this()` and `super()` cannot both be explicitly used in the same constructor.
6. Both can execute through different constructors in a chain.
7. Constructors are neither inherited nor overridden.
8. Abstract classes can have constructors.
9. Constructor chaining follows a call-and-return execution sequence.
