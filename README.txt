# OOP-ASYNC-TASK
Task related to lecture 3
Comparison Table: Inheritance vs. Composition vs. Aggregation

Feature          | Inheritance                  | Composition                       | Aggregation
-----------------+------------------------------+-----------------------------------+----------------------------
Relationship     | IS-A                         | PART-OF / Owns                    | HAS-A / Uses 
Example (Lect.3) | Student extends Person       | Car owns Engine                   | Car has Driver
Keyword / Syntax | extends                      | Field (often private final)       | Field (can be changed/setter)
Lifetime         | Single class hierarchy       | Dependent (part belongs to whole) | Independent (both survive separately)
Coupling         | Tightly coupled              | Tightly coupled                   | Loosely coupled
Code Reuse       | Reuses superclass methods    | Reuses via owning object          | Best for code reuse
