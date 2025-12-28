# Why ArrayList instead of Array
- ArrayList is typically used instead of an array when the number of elements needed is unknown or subject to frequent changes
- In our current system there is scope for frequent changes in terms of courses,enrollments
- The main advantage of an ArrayList is that it automatically resizes as elements are added or removed, so we don't need to specify the size upfront
- ArrayList is part of the Java Collections Framework and provides a variety of useful built-in methods for operations

# Static members Usage and why
Where

- I used static members in the IdGenerator utility class.
- IDs must be unique across the entire application 
- Static fields are shared at the class level, not per object 
- This ensures:
  - No duplicate IDs 
  - Centralized ID generation logic
- I also made the constructor private to prevent object creation, since the class is meant to be used only through static methods.

# Inheritance Usage and why
Where

- I used inheritance by creating a Person base class and extending it in Student.
- Students share common attributes like:
  - id 
  - name 
  - email
- Inheritance avoids code duplication and the shared behavior stays in the base class
- Helps in Reusability of common fields and methods
- Ability to demonstrate polymorphism by overriding getDisplayName() method