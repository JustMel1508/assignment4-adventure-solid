Adventure Time Multiverse API (Assignment 4)

This project is a refactored version of the Multiverse API, designed to demonstrate **SOLID architecture**, **Layered Architecture**, and **Advanced OOP features** (Generics, Reflection, Lambdas) using Java and PostgreSQL.

---

A. SOLID Documentation

 1. Single Responsibility Principle (SRP)
Every class in the application has a single, well-defined purpose:
* Controller (`AdventureController`): Only delegates requests from the client (`Main`) to the Service layer. It contains no business logic.
* Service (`WorldService`, etc.): Handles business rules and validation (e.g., checking for empty names or negative power levels).
* Repository (`WorldRepository`, etc.): Handles raw database operations (SQL queries) and mapping `ResultSet` to objects.
* Utils (`DatabaseConnection`): Solely responsible for establishing the JDBC connection.

 2. Open/Closed Principle (OCP)
The application is open for extension but closed for modification.
* The `CharacterBase` abstract class defines the core behavior.
* New character types (e.g., `Wizard`, `Robot`) can be added by creating new subclasses extending `CharacterBase` without modifying the existing logic in the Service or Repository layers.

3. Liskov Substitution Principle (LSP)
Subclasses (`Hero`, `Villain`) can be substituted for their base class (`CharacterBase`) without breaking the application.
* In `AdventureController`, the `getAllCharacters()` method returns a `List<CharacterBase>`. The application processes both Heroes and Villains uniformly using this base reference.

 4. Interface Segregation Principle (ISP)
Interfaces are kept narrow and specific:
* `Validatable`: Contains only validation-related methods (`validate`, `check`).
* `ICrudRepository<T>`: Contains only standard CRUD operations needed for database access.

 5. Dependency Inversion Principle (DIP)
High-level modules do not depend on low-level modules; both depend on abstractions.
* The `AdventureController` depends on the **Service layer** classes.
* The Services depend on the **Repository layer**.
* This ensures that changes in the database implementation (low-level) do not affect the controller logic (high-level).

---

 B. Advanced OOP Features

 1. Generics
Used in the Repository layer to avoid code duplication.
* Interface: `ICrudRepository<T>` defines common operations like `create(T entity)` and `getAll()`.
* Usage: Implemented by `WorldRepository`, `CharacterRepository`, and `QuestRepository` to handle specific types safely.

2. Lambdas
Used in `Main.java` (via Controller) for sorting collections efficiently.

* This concisely defines a Comparator strategy to sort characters by power level (descending).

3. Reflection
   Used in ReflectionUtils.java to inspect objects at runtime.

* Usage: The method inspectClass(Object obj) iterates through all declared fields (including private ones) of the Quest object and prints their values to the console dynamically.

4. Interface Default/Static Methods
   Implemented in the Validatable interface:

* Method: default void check() provides a standard logging mechanism before validation.

 * Static Method: static boolean isNotNull() provides a utility check for null objects.
---

C. OOP Documentation

 Abstract Class + Subclasses
* Abstract Parent: `CharacterBase` (extends `BaseEntity`). It holds shared fields like `powerLevel` and `worldId`.
* Subclasses:
    * Hero: Implements `getRole()` as "HERO".
    * Villain: Implements `getRole()` as "VILLAIN".

Composition Relationships
* Quest → World: The `Quest` class contains a `private World world` field. A quest is tightly coupled to a specific world; it cannot exist without this relationship (**Composition**).

Polymorphism Examples
* [cite_start]The `CharacterRepository` creates either a `Hero` or `Villain` object based on the "type" string in the database .
* When calling `toString()` or `getRole()` on a list of `CharacterBase`, the specific implementation of the subclass is executed at runtime.

UML Diagram

![Program Output](docs/screenshots/uml.png)

---

D. Database Section

 Schema The project uses PostgreSQL with the following tables:
1.  worlds: Stores locations (`id`, `name`, `universe_type`).
2.  characters: Stores entities (`id`, `name`, `power_level`, `type`, `world_id`).
3.  quests: Stores tasks (`id`, `title`, `required_power`, `world_id`).

Constraints
* Primary Keys: `id` (SERIAL) for all tables.
* Foreign Keys: `characters.world_id` and `quests.world_id` reference `worlds.id`.
* Unique: `name` in worlds/characters, `title` in quests.
* Check: `power_level > 0` validation handled in schema and application.

 Sample Inserts
```sql
INSERT INTO worlds(name, universe_type) VALUES ('Land of Ooo', 'Canon');
INSERT INTO characters(name, power_level, type, world_id) VALUES ('Finn', 85, 'HERO', 1);
INSERT INTO quests(title, required_power, access_type, world_id) VALUES ('Save Princess', 50, 'ANY', 1); 
```

E. Architecture Explanation

Roles 
1. Controller (`AdventureController`): The entry point. It receives input from `Main` and calls the Service. It does not contain business logic.
2.  Service (`CharacterService`, etc.): Validates input (e.g., checking if `power > 0`) and enforces business logic (e.g., checking quest requirements). It delegates data storage to the Repository.
3.  Repository (`CharacterRepository`, etc.): Executes low-level JDBC SQL statements to communicate with the database.

Request/Response Behavior 
1.  Request: `Main` calls `controller.createCharacter(hero)`.
2.  Logic:
    * Controller calls `service.createCharacter`.
    * Service calls `hero.validate()`.
    * If valid, Service calls `repo.create(hero)`.
3.  DB: Repository runs the `INSERT INTO...` SQL command and returns the object with the newly generated ID.
4.  Response: The fully created object is returned up the chain back to `Main`.

---

F. Execution Instructions

Requirements 
* Java Development Kit (JDK): Version 17 or higher.
* Database: PostgreSQL installed and running.
* Build Tool: Maven.

How to Compile and Run 
1.  Database Setup:
    * Open pgAdmin 4.
    * Create a new database named `multiverse_db`.
    * Open the Query Tool and run the script located at `src/main/resources/schema.sql`.
2.  Configuration:
    * Open `src/main/java/org/example/utils/DatabaseConnection.java`.
    * Ensure the `USER` and `PASS` variables match your local PostgreSQL credentials.
3.  Run:
    * Open `src/main/java/org/example/Main.java`.
    * Click the Run button in IntelliJ IDEA.

---

G. Screenshots
![Program Output](docs/screenshots/1.jpg)
![Program Output](docs/screenshots/2.jpg)
![Program Output](docs/screenshots/3.jpg)
![Program Output](docs/screenshots/4.jpg)

---

H. Reflection 

I learned how to restructure a monolithic application into a Layered Architecture. I gained practical experience with Generics to reduce code duplication in repositories and used Reflection to inspect objects dynamically at runtime.

Challenges
The main challenge was strictly separating the Controller from the Repository. I initially had them connected directly, but refactoring to include a Service Layer required changing the logic flow and correctly handling exceptions  at the service level.

Value of SOLID Architecture
Applying SOLID principles made the code significantly more modular:
* SRP made debugging easier because errors were localized to specific layers (e.g., SQL errors in Repository, logic errors in Service).
* OCP allows me to add new features (like new Quest types) without breaking the existing database logic.
* The architecture is now much more maintainable and ready for future expansion.