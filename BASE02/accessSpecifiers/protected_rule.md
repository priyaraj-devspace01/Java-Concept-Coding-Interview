# Java: Protected Access Across Packages

## 1. Basic Rule
`protected` members are accessible:
- Within the same package (even without inheritance).
- In subclasses, even across different packages, subject to additional restrictions.

## 2. Important Rule Across Packages
When a subclass accesses an inherited protected **instance member** from another package:
- Access through `this` → Allowed.
- Access through `super` → Allowed.
- Access through an object of its own subclass type → Allowed.
- Access through a parent-class reference → Not allowed.
- Access through a sibling subclass reference → Not allowed.

## 3. Pseudocode

```java
// Package 1
class A {
    protected void display() {}
}

// Package 2
class B extends A {
    void test() {

        display();        // ALLOWED
        this.display();   // ALLOWED
        super.display();  // ALLOWED

        B b = new B();
        b.display();      // ALLOWED

        A a = new A();
        a.display();      // ERROR

        C c = new C();
        c.display();      // ERROR (sibling subclass)
    }
}

class C extends A {
}
```

## 4. Why Does Sibling Access Fail?

```text
       A (Parent)
       /       \
      B         C
   (Subclass) (Subclass)
```

B and C both inherit from A, but B cannot access A's protected instance member through a C reference when they are in different packages.

**Rule:** The reference type must be B or a subtype of B.

## 5. Anonymous Inner Class

```java
A obj = new A() {
    void test() {
        display();  // ALLOWED
    }
};
```

Why? An anonymous class extending A is also a genuine subclass of A. It follows the same protected-access rules as a named subclass.

## 6. Interview Keywords

- `protected` = Package access + restricted subclass access.
- Reference-type restriction = Applies to protected instance-member access across packages.
- Anonymous inner class = Unnamed subclass or interface implementation.
- Anonymous classes have NO special protected-access privileges.

**Java Specification:** JLS §6.6.2 — Details on protected access.