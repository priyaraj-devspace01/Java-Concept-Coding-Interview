# Types of Classes in Java — Interview Notes

## 0. Big Picture

```
Classes in Java
├── Top-level
│   ├── Concrete class
│   ├── Abstract class
│   ├── Final class
│   └── (also: Interface, Enum, Record — related types)
└── Nested (class inside a class)
    ├── Static nested class
    └── Inner (non-static) class
        ├── Member inner class
        ├── Local inner class        (inside a method)
        └── Anonymous inner class    (no name)
```

- **Top-level class** access: only `public` or package-private (default). Never `private`/`protected`.
- **Nested class** access: can be `public`, `protected`, default, or `private`.

---

## 1. Concrete Class

- A normal class where **every method has an implementation** (body).
- Can be instantiated with `new`.
- Can have fields, constructors, methods, static members, blocks.
- Can **extend** one class and **implement** many interfaces (can be a subclass).
- Must implement all abstract methods inherited from an abstract parent/interface, otherwise it must itself be declared `abstract`.

```java
class Animal {
    void sound() { System.out.println("generic sound"); }
}
class Dog extends Animal {                 // concrete subclass
    @Override void sound() { System.out.println("bark"); }
}
Animal a = new Dog();                      // OK
```

**Access modifiers**
| Modifier | Top-level class | Meaning |
|---|---|---|
| `public` | Yes | visible everywhere (file name must match class name) |
| default (none) | Yes | visible in same package |
| `protected` | No (nested only) | package + subclasses |
| `private` | No (nested only) | only inside the outer class |

> Correction to remember: `private`/`protected` apply to **members** and **nested classes**, not to a top-level class.

---

## 2. Abstract Class

- Declared with `abstract`; **cannot be instantiated**.
- Can contain **both** abstract methods (no body) and concrete methods (with body).
- Can have constructors (called via `super()` from subclass), fields, static methods, final methods.
- A class with **≥1 abstract method must be abstract**; the reverse is not required (abstract class may have zero abstract methods).
- Subclass must implement all abstract methods or be abstract itself.
- Cannot be `final` (contradiction) and abstract methods cannot be `private`, `static`, or `final`.

```java
abstract class Shape {
    String name;
    Shape(String name) { this.name = name; }   // constructor allowed
    abstract double area();                    // no body
    void display() { System.out.println(name + " " + area()); }  // concrete
}
class Circle extends Shape {
    double r;
    Circle(double r) { super("Circle"); this.r = r; }
    double area() { return Math.PI * r * r; }
}
// Shape s = new Shape("x");   // compile error
Shape s = new Circle(2);       // OK (polymorphism)
```

**When to use**: shared state + shared code + a template that subclasses must complete (Template Method pattern).

---

## 3. Final Class (bonus)

- `final class X` → **cannot be extended**. Example: `String`, `Integer`.
- Used for immutability and security.

---

## 4. Nested Classes (class inside a class)

**Why**: logical grouping, better encapsulation, readability, access to outer's private members.

### 4.1 Static Nested Class

- Declared `static` inside the outer class.
- **Does not need an outer instance**: `Outer.Nested n = new Outer.Nested();`
- Can access only **static** members of outer directly (instance members only via an outer object reference).
- Can have its own static and instance members.
- Use case: Builder pattern, helper classes (`Map.Entry`), `HashMap.Node`.

```java
class Outer {
    static int sCount = 10;
    int iCount = 20;
    static class Nested {
        void show() {
            System.out.println(sCount);          // OK
            // System.out.println(iCount);       // error without Outer object
        }
    }
}
Outer.Nested n = new Outer.Nested();
```

### 4.2 Inner Class (Non-static / Member Inner)

- Needs an **outer instance**: `Outer.Inner in = outer.new Inner();`
- Holds an implicit reference to outer (`Outer.this`).
- Can access **all** outer members, including `private`, static and instance.
- **Cannot** have static members in older Java (≤15; allowed since Java 16).
- Memory caveat: keeps outer alive → possible **memory leak**.

```java
class Outer {
    private int x = 5;
    class Inner {
        void show() { System.out.println(x + " " + Outer.this.x); }
    }
}
Outer o = new Outer();
Outer.Inner in = o.new Inner();
```

### 4.3 Local Inner Class

- Defined **inside a method/block**; visible only there.
- Can use local variables of the method only if they are **final / effectively final**.
- No access modifiers (`public`/`private`/`static` not allowed on it).

```java
void run() {
    int base = 10;                 // effectively final
    class Helper { int add(int a) { return a + base; } }
    System.out.println(new Helper().add(5));
}
```

### 4.4 Anonymous Inner Class

- **No name**; declared and instantiated in one expression.
- Either **extends a class** or **implements an interface** (only one, not both).
- Used for one-time implementations: listeners, `Runnable`, `Comparator`.
- Cannot have a constructor (no name); can use an instance initializer block `{ }`.
- Captures effectively final local variables.
- Compiled as `Outer$1.class`.
- For **functional interfaces**, a **lambda** is preferred (shorter, no extra class file, `this` refers to enclosing class).

```java
// implementing an interface
Runnable r = new Runnable() {
    public void run() { System.out.println("anon run"); }
};

// extending a class
Animal a = new Animal() {
    @Override void sound() { System.out.println("custom sound"); }
};

// lambda equivalent
Runnable r2 = () -> System.out.println("lambda run");
```

---

## 5. Quick Comparison

| Feature | Concrete | Abstract | Static Nested | Inner | Local | Anonymous |
|---|---|---|---|---|---|---|
| Instantiable | Yes | No | Yes | Yes (via outer) | Yes (in scope) | Yes (once, inline) |
| Has name | Yes | Yes | Yes | Yes | Yes | **No** |
| Abstract methods | No | Yes | No | No | No | No |
| Needs outer object | – | – | **No** | **Yes** | Yes (if in instance method) | Yes (if in instance context) |
| Access outer private | – | – | Only via object/static | **Yes** | Yes | Yes |
| Can have constructor | Yes | Yes | Yes | Yes | Yes | **No** |
| Extra `.class` file | – | – | `Outer$Nested` | `Outer$Inner` | `Outer$1Helper` | `Outer$1` |

---

## 6. Static Nested vs Inner (most-asked)

| Point | Static Nested | Inner |
|---|---|---|
| Outer instance needed | No | Yes |
| Access outer instance members | No (needs reference) | Yes, directly |
| Static members inside | Yes | Only Java 16+ |
| Memory | No hidden outer ref | Hidden ref to outer |
| Creation | `new Outer.Nested()` | `outer.new Inner()` |

---

## 7. Abstract Class vs Interface (follow-up question)

| Point | Abstract class | Interface |
|---|---|---|
| Methods | abstract + concrete | abstract + `default` + `static` + `private` |
| Fields | any kind | `public static final` only |
| Constructor | Yes | No |
| Inheritance | extend **one** | implement **many** |
| State | Can hold instance state | No instance state |
| Use when | "is-a" with shared code/state | capability / contract |

---

## 8. Interview Q&A (rapid fire)

1. **Can an abstract class have a constructor?** Yes; invoked through `super()` from the subclass.
2. **Can an abstract class have no abstract methods?** Yes; used to prevent instantiation.
3. **Can we instantiate an abstract class?** No. Anonymous subclass of it is allowed: `new Shape("x") { double area(){...} }`.
4. **Can abstract and final be combined?** No.
5. **Can abstract methods be private/static?** No.
6. **Can a top-level class be private/protected?** No.
7. **Can an inner class access private members of outer?** Yes (and vice versa via an object).
8. **Why must captured local variables be effectively final?** The inner object may outlive the method; the captured copy must stay consistent.
9. **Can an anonymous class have a constructor?** No; use an initializer block.
10. **Can an anonymous class extend a class and implement an interface?** No, only one of them.
11. **Static nested vs inner?** Static nested needs no outer instance; inner does.
12. **Lambda vs anonymous class?** Lambda is only for functional interfaces, no new scope for `this`, no separate class file; anonymous can extend classes and have state.
13. **Can a static nested class be instantiated without the outer?** Yes.
14. **Can an interface be nested in a class?** Yes, it is implicitly static.
15. **Can a nested class be abstract/final?** Yes, any nested class can be.

---

## 9. One-Line Summary (memorize)

- **Concrete** → complete, instantiable.
- **Abstract** → partial, abstract + concrete methods, not instantiable.
- **Final** → cannot be extended.
- **Static nested** → no outer instance needed.
- **Inner** → tied to an outer instance, accesses all outer members.
- **Local** → inside a method, scope-limited.
- **Anonymous** → nameless, one-shot, extends a class **or** implements an interface.
