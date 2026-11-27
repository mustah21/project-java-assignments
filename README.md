# Project Java Assignments
 
Java exercises building up to a simple discrete-event simulation of customers queueing at a service point.
 
## Projects
 
| Folder | Topic | Description |
|--------|-------|-------------|
| `java1_1` | Customer queue | `Customer`, `ServicePoint` and `CustomerGenerator`: customers join a queue and are served with random service times, then the average service time is printed |
| `java1_2` | Event list | `Event` and `EventList` use a `PriorityQueue` to keep `ARRIVAL` and `EXIT` events ordered by time |
| `java1_3` | Simulation building blocks | `Task2`: random ages from a weighted distribution. `Task5`: singleton `Clock`. `Task6`/`Task7`: arrival process using Beta-distributed inter-arrival times, feeding a service point |
 
## Tech Stack
 
- Java
- IntelliJ IDEA project files (`.iml`)
- `eduni.distributions` library, needed by `java1_3` `Task6` and `Task7` (add its jar to the module dependencies)
## Running
 
Open the repo in IntelliJ IDEA and run the `main` method of the class you want:
 
- `java1_1`: `CustomerGenerator`
- `java1_2`: `Main`
- `java1_3`: `Task2.Age`, `Task5.Clock` or `Task7.Main`
 
