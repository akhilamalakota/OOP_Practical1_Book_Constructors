# OOP Practical 1 — Book Class and Constructors (AM25417406)

## Aim
Model a Book or Vehicle class with fields and default, parameterised and overloaded
constructors, and write a driver class that creates several objects to demonstrate
every constructor.

## Class Design
`Book` has private fields: `title`, `author`, `price`, `pages`.

| Constructor | Signature | Purpose |
|---|---|---|
| Default | `Book()` | Sets safe default values (`Untitled`, `Unknown`, 0.0, 0). |
| Parameterised | `Book(String title, String author, double price, int pages)` | Initialises all fields from arguments. |
| Overloaded (2-arg) | `Book(String title, String author)` | Supplies default price/pages; demonstrates constructor overloading (same name, different parameter list). |
| Copy | `Book(Book other)` | Creates a new object with the same state as another Book. |

## Driver (`BookDemo`)
Creates four objects, one per constructor, calls `display()` for each, and shows
`b2 == b4` is `false` (copy constructor makes a separate heap object with equal data).

## How to compile and run
```bat
javac BookDemo.java
java BookDemo
```

## Files
- `BookDemo.java` — Book class + driver.
- `output.txt` — real program output.
- `screenshots/` — output screenshot.
