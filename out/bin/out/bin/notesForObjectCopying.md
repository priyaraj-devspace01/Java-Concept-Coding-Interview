# Java: Shallow Copy, Deep Copy & Copy Constructor

## 1. Object Copying in Java

Object copying means creating a new object using the state of an existing object.

Java has two important copying concepts:

- **Shallow Copy:** Creates a new outer object but shares references to nested objects.
- **Deep Copy:** Creates a new outer object and independently copies nested mutable objects.

---

## 2. Shallow Copy

A shallow copy creates a new object, but copies reference values as they are.

### Example

```java
class Address {
    String city;
}

class Employee {
    String name;
    Address address;
}

public class Main {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        e1.name = "Raj";
        e1.address = new Address();
        e1.address.city = "Bhubaneswar";

        Employee e2 = new Employee();

        e2.name = e1.name;
        e2.address = e1.address;

        System.out.println(e1 == e2);                 // false
        System.out.println(e1.address == e2.address); // true
    }
}
```

### Memory Behaviour

- `e1` and `e2` point to different Employee objects.
- Both Employee objects point to the same Address object.
- Changes to the shared Address object are visible through both references.

```java
e2.address.city = "Cuttack";

System.out.println(e1.address.city); // Cuttack
```

**Important:** A shallow copy does not mean that all fields are shared. Primitive fields are copied by value. Reference fields are copied as references.

---

## 3. Deep Copy

A deep copy creates a new outer object and independently copies its nested mutable objects.

### Example

```java
class Address {
    String city;
}

class Employee {
    String name;
    Address address;

    Employee deepCopy() {
        Employee copy = new Employee();

        copy.name = this.name;

        copy.address = new Address();
        copy.address.city = this.address.city;

        return copy;
    }
}
```

Usage:

```java
Employee e2 = e1.deepCopy();
```

Now:

```java
System.out.println(e1 == e2);                 // false
System.out.println(e1.address == e2.address); // false
```

Changing the copied Address does not affect the original:

```java
e2.address.city = "Cuttack";

System.out.println(e1.address.city); // Bhubaneswar
```

**Important:** Deep copying requires recursively copying the relevant mutable objects in the object graph. Copying only the outer object is insufficient.

---

## 4. Shallow Copy vs Deep Copy

| Feature | Shallow Copy | Deep Copy |
|---|---|---|
| Outer object | New | New |
| Primitive fields | Values copied | Values copied |
| Reference fields | References copied | Referenced mutable objects copied |
| Nested mutable objects | Shared | Independent |
| Memory consumption | Usually lower | Usually higher |
| Implementation | Simpler | More complex |

---

## 5. Copy Constructor

A copy constructor is a user-defined constructor that accepts an object of the same class and initializes a new object using its state.

**Important:** Java does not automatically provide a copy constructor. Unlike C++, it must be implemented explicitly.

### Example

```java
class Employee {

    String name;
    int salary;

    // Normal constructor
    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // Copy constructor
    Employee(Employee other) {
        this.name = other.name;
        this.salary = other.salary;
    }
}
```

Usage:

```java
Employee e1 = new Employee("Raj", 50000);

// Create a new object using the existing object
Employee e2 = new Employee(e1);
```

Output:

```java
System.out.println(e1 == e2);       // false
System.out.println(e1.name.equals(e2.name)); // true
```

The two objects are different, but their copied field values are equal.

### Why is this a shallow copy?

Consider:

```java
class Address {
    String city;
}

class Employee {

    String name;
    Address address;

    Employee(Employee other) {
        this.name = other.name;
        this.address = other.address;
    }
}
```

This line:

```java
this.address = other.address;
```

copies the reference, not the Address object.

Therefore, this copy constructor performs a shallow copy.

---

## 6. Deep Copy Using a Copy Constructor

To implement deep copying, create a separate Address object.

```java
class Address {

    String city;

    Address(Address other) {
        this.city = other.city;
    }
}

class Employee {

    String name;
    Address address;

    Employee(Employee other) {
        this.name = other.name;

        if (other.address != null) {
            this.address = new Address(other.address);
        }
    }
}
```

Now the copied Employee has an independent Address object.

---

## 7. Copy Constructor vs clone()

Java also provides object cloning through `Object.clone()`.

### Example

```java
class Employee implements Cloneable {

    String name;
    Address address;

    @Override
    protected Employee clone() throws CloneNotSupportedException {
        return (Employee) super.clone();
    }
}
```

`super.clone()` performs a field-by-field shallow copy.

Even though it creates a new Employee object, nested reference fields remain shared.

### Comparison

| Feature | Copy Constructor | clone() |
|---|---|---|
| Implementation | Explicit constructor | Overrides clone() |
| Shallow copy | Possible | Default behaviour |
| Deep copy | Possible | Requires manual implementation |
| Cloneable interface | Not required | Required |
| Customisation | Flexible | More restrictive |
| Readability | Generally clearer | More complicated API |

---

## 8. Important Interview Concepts

### Q1. Does Java have a built-in copy constructor?

No. Java developers implement copy constructors manually.

### Q2. Is a copy constructor always a deep copy?

No. It can implement either shallow or deep copying.

### Q3. What happens when we write this?

```java
this.address = other.address;
```

The reference is copied. Both objects point to the same Address object.

### Q4. What happens when we write this?

```java
this.address = new Address(other.address);
```

A new Address object is created using the existing Address object's state, assuming that Address copy constructor is implemented correctly.

### Q5. Does String need deep copying?

Usually no. String is immutable, so sharing String references is safe.

---

## 9. Key Takeaways

- Shallow copy creates a new outer object but shares nested references.
- Deep copy creates independent copies of nested mutable objects.
- Copy constructors are manually implemented in Java.
- A copy constructor can implement shallow or deep copying.
- `Object.clone()` performs shallow copying by default.
- Immutable objects such as String can safely be shared between copies.
- Always consider null references and nested object relationships when implementing deep copying.

---

## 10. Practice Questions

### Output-based question 1

```java
class Address {
    String city;
}

class Employee {
    Address address;

    Employee(Employee other) {
        this.address = other.address;
    }
}
```

Is this shallow or deep copying? Explain.

### Output-based question 2

```java
Employee e1 = new Employee();
e1.address = new Address();
e1.address.city = "Delhi";

Employee e2 = new Employee(e1);

e2.address.city = "Mumbai";

System.out.println(e1.address.city);
```

Predict the output.

### Conceptual question 3

Why is a copy constructor generally more flexible than relying directly on `Object.clone()`?

### Conceptual question 4

If an Employee object contains:

- `int id`
- `String name`
- `Address address`

Which fields can safely share references, and which might need independent copying for a deep copy?

### Conceptual question 5

Can a deep copy contain references to the same immutable objects as the original object? Explain.

--- 

**Interview definition to remember:**

A copy constructor is a user-defined constructor that creates a new object by initializing it from another object of the same class. Depending on how reference fields are handled, it can implement shallow or deep copying.