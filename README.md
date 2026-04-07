# CSD214 w26 Lecture 8 Starter App
- [Lecture 8...](https://docs.google.com/document/d/1DqL55GGoQbX6LO9NgkX5eCzmMfDRyoH_PEh4T4bo9QQ/edit?usp=sharing)

The Vanishing Act: In Lab 5, we had to write logic for every repository. In Lab 6, we just wrote an interface. How does Spring replace the coding?

    Answer: Spring uses something called Query Method Derivation, where it sees the codes interface and objects already created, and through trigger words, it creates the logic for the method

The Power of Annotations: If you forgot @Service, what would happen?

    Answer: If @Service was forgotten, the Spring Component would skip the class entirely

Constructor Injection vs. New: Why is it better?

    Answer: Because of IoC, testing and Immutability

Profiles vs. Lab 5 Menu: Why is the Profile approach better for real-world deployment?

    Answer: IRL work will require more than just a terminal application. Changing the application features through the back end can be dangerous, for example in case you forget to change the environment from pro to dev.


1. What does "Inversion of Control" (IoC) mean in the context of Spring Boot?
   B. The framework (Spring) manages the object lifecycle and dependencies instead of the developer.

2. Which annotation is used to tell Spring that a class is a Business Logic component?
   C. @Service


3. What happens if you have two classes that implement the same Interface and try to inject that Interface into a constructor?
   B. Spring throws an Ambiguous Bean exception unless you use @Qualifier.



4. How does Spring Data JPA know how to execute
   B. It parses the method name and generates the SQL query automatically.


5. Which annotation is the "parent" of @Service and @Repository?
   C. @Component


6. What is "Constructor Injection"?
   B. Defining dependencies in the constructor so Spring can provide them automatically.


7. In
   B. A Spring Profile.


8. When using
   B. The data type of the Entity's Primary Key (@Id).


9. Why is
   B. It ensures that if one database operation fails, the entire transaction is rolled back.

10. What is the Spring "Bean"?
    B. An object that is instantiated, assembled, and managed by the Spring IoC container.


11. Which annotation includes
    B. @SpringBootApplication


12. To use an H2 database for testing and MySQL for production, how many
    B. Zero (Configuration is done in properties/profiles)


13. What interface do you implement to make a class run immediately after the Spring container starts?
    B. CommandLineRunner


14. What does the
    A. This class handles Data Access logic.


15. If class A requires class B, and class B requires class A, what happens in Spring?
    B. A "Circular Dependency" error occurs at startup.


16. Which Maven dependency provides the
    B. spring-boot-starter-data-jpa



17. How do you activate the "prod" profile from the command line?
    A. mvn spring-boot:run -Dspring-boot.run.profiles=prod


18. What is the main benefit of "Loose Coupling"?
    B. You can change one part of the system (like the DB) without breaking other parts (like the UI).


19. What does
    B. Tells the database to automatically increment the Primary Key ID.


20. In Spring Boot, who is the "Assembler"?
    B. The ApplicationContext (IoC Container).
