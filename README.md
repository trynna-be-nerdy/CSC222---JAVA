# CSC 222 – Object-Oriented Programming in Java

This repository holds my coursework for **CSC 222**, an object-oriented programming course taught in Java. The projects work through the core ideas of OOP: classes and objects, encapsulation, constructors and overloading, inheritance, interfaces and polymorphism, `equals`/`compareTo` contracts, file I/O, and object serialization.

The graded programming assignments are in the [`Mod1PA-KSriva`](Mod1PA-KSriva) folder. The `.java` files at the root are early warm-up and note files from the start of the course.

---

## Repository layout

```
CSC222 - JAVA/
├── Mod1PA-KSriva/                     # Module programming assignments
│   ├── Car garage and Driving/        # Car + Garage simulation
│   ├── Rat Crossing Desert/           # Interface-driven grid simulation
│   │   └── DesertRatInterfaces/
│   └── Students and Universities/     # Inheritance, sorting, file I/O, serialization
├── firstprogram.java                  # Hello World + notes on method modifiers
├── main.java                          # Early syntax notes (variables, operators)
├── Rectangle.java                     # Empty class stub
└── LICENSE                            # MIT
```

Each project is also an Eclipse project (`.project` / `.classpath`), so you can import it into Eclipse, or build it from the command line as shown below.

---

## Projects

### 1. Car Garage and Driving

**Folder:** [`Mod1PA-KSriva/Car garage and Driving`](Mod1PA-KSriva/Car%20garage%20and%20Driving)

A menu-driven console program that runs a parking garage full of cars. You can add cars (entered by hand or generated at random), refuel them, and take them out for a drive. A car that runs out of gas during a trip is lost.

| Class | Role |
|-------|------|
| `Car` | Stores constant data (make, model, year, tank size, best MPG, optimal speed) and changing state (color, fuel, odometer, trip odometer). Handles refueling and driving. |
| `Garage` | Holds cars in a fixed-size `Car[]`. Parks, removes, refuels, and lists cars. Spaces are numbered from 1. |
| `CarGarageDriver` | The interactive menu: refuel (A), drive (B), add car (C), quit (Q). Includes input validation helpers. |
| `testerPackage.CarTester` | Instructor-style test driver that checks the `Car` API, including the difference between `equals(Car)` and reference equality. |

**OOP concepts:**
- **Encapsulation:** the user talks only to `Garage`, and `Garage` talks to `Car`. Fields are private and exposed through getters and setters.
- **Constructor overloading:** a no-argument constructor builds a random car; a seven-argument constructor builds one from user input.
- **Overloading vs. overriding:** `equals(Car)` compares year, make, and model, while the inherited `equals(Object)` still compares references.
- **Modeling behavior:** fuel economy drops the further the trip speed is from the car's optimal speed, with a minimum MPG floor. `addFuelToTank` reports how much room is left, or how much fuel didn't fit.

---

### 2. Rat Crossing Desert

**Folder:** [`Mod1PA-KSriva/Rat Crossing Desert/DesertRatInterfaces`](Mod1PA-KSriva/Rat%20Crossing%20Desert/DesertRatInterfaces)

A simulation in which rats try to cross an *N × N* desert from `(0,0)` to `(N-1,N-1)`, moving one random step at a time in one of eight directions. Every cell a rat enters either wears it down or refreshes it. Rats die of exhaustion, or fall into holes that can make them vanish or send them to another hole. New rats keep starting until one makes it across. The program then prints statistics and a map of the successful path.

| Type | Role |
|------|------|
| `interfacePackage.*` | Instructor-provided contracts: `DesertInterface`, `CellInterface`, `HoleInterface`, `RatInterface`, `RatStatusInterface`. |
| `ControlDriver` | Static driver. Asks for the desert size, controls the timing of each move, and starts a new rat when one is lost. |
| `Desert` | Builds the grid of cells and holes (about 10% holes), moves rats, tracks every rat's path, and prints the results. |
| `Cell` | Houses a rat, randomly wears it down or refreshes it, and keeps a graveyard of rats that died there. |
| `Hole` | Extends `Cell`. The rat escapes (10%), is moved to another hole (80%), or stays (10%). Counts lost rats. |
| `Rat` | Unique ID, exhaustion level (max 20), and a random direction for each move. |
| `RatStatus` | Pairs a rat's ID with its state (`0` waiting, `1` gone, `-1` finished). |
| `ObjectGenerator` | Static factory that returns interface types, so the driver never depends on concrete classes. |

**OOP concepts:**
- **Programming to interfaces:** every class talks to the others only through interface types.
- **Inheritance and polymorphism:** `Hole` extends `Cell` and overrides `receiveRat`. The desert treats both as `CellInterface`.
- **Factory pattern:** `ObjectGenerator` centralizes object creation.
- **Static vs. instance members:** a static rat counter for IDs and a static registry of holes.

Full IPO, class descriptions, and algorithm are in [`DOCUMENTATION.txt`](Mod1PA-KSriva/Rat%20Crossing%20Desert/DesertRatInterfaces/DOCUMENTATION.txt).

---

### 3. Students and Universities

**Folder:** [`Mod1PA-KSriva/Students and Universities`](Mod1PA-KSriva/Students%20and%20Universities)

A batch-processing program. It reads student and university records from comma-separated text files, sorts them, removes duplicates, and calculates each student's bill: tiered tuition, late fee, incidental fee, health care, and meal plan. It writes a formatted per-university billing report and saves all objects to binary files with Java serialization.

| Class | Role |
|-------|------|
| `Name` | Immutable first/middle/last name. Sorted by last, first, then middle name. |
| `Person` | Name, age, gender, address, and phone. Base class for `Student`. |
| `Student` | Extends `Person` with student ID, university, credits, in-state status, health plan, meal plan, and late-fee flag. |
| `University` | Address plus all rate tables. Calculates tiered tuition (1–11, 12–18, 18+ credits), health care, late fee, capped incidental fee, and meal plan cost. |
| `UniversityReport` | Writes the 80-column report: a header for each university, a bill for each student, university totals, and a list of students with no matching university. |
| `StudentsAndUniversities` | Main program. Parses input files, runs a generic bubble sort and duplicate removal, matches students to universities, writes the report, and serializes the objects. |
| `testerPackage.ObjectFileReader` | Reads `Students.dat` and `Universities.dat` back and prints every object, which confirms serialization worked. |

**Input / output files:**
- `StudentFile.txt`: student records (17 fields per line; the first line is the record count)
- `Universities9.txt`: university records (21 fields per line)
- `UniversityReport.txt`: generated billing report
- `Students.dat`, `Universities.dat`: generated serialized objects

**OOP concepts:**
- **Inheritance:** `Student extends Person`, with `super(...)` constructors and a `toString` that builds on the parent's.
- **Composition:** a `Person` *has a* `Name`.
- **Interfaces:** `Comparable<T>` for natural ordering and `Serializable` for object persistence.
- **Correct `equals` / `hashCode`:** both overridden so `ArrayList.contains()` finds duplicates.
- **Generics:** `bubbleSort` and `removeDuplicates` work on any `Comparable` type.
- **File I/O and exception handling:** `BufferedReader`, `PrintWriter`, `ObjectOutputStream`/`ObjectInputStream`, try-with-resources, and skipping malformed lines.

---

## Building and running

You need a JDK (Java 8 or later). Run each command from inside the project's folder.

**Car Garage and Driving**
```bash
javac -d out classPackage/*.java testerPackage/*.java
java -cp out classPackage.CarGarageDriver      # interactive garage menu
java -cp out testerPackage.CarTester           # Car class tester
```

**Rat Crossing Desert** (from `Rat Crossing Desert/DesertRatInterfaces`)
```bash
javac -d out src/interfacePackage/*.java src/classPackage/*.java
java -cp out classPackage.ControlDriver
```

**Students and Universities** (the input `.txt` files must be in the working directory)
```bash
javac -d out classPackage/*.java testerPackage/*.java
java -cp out classPackage.StudentsAndUniversities   # writes UniversityReport.txt and the .dat files
java -cp out testerPackage.ObjectFileReader         # reads the .dat files back
```

---

## License

Released under the [MIT License](LICENSE).
