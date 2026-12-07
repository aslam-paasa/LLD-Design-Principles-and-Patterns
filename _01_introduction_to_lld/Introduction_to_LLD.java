package _01_introduction_to_lld;

/**
 * What is LLD?
 * - LLD is the plan & design before your code.
 * - It's the bridge between the architecture and actual implementation.
 * 
 * Example: BookMyShow
 * - Which classes will exist?                      ->  User, Ticket, Payment classes
 * - What each class knows  (properties) ?          ->  name, price, description
 * - What each class can do (methods)    ?          ->  book(), pay(), cancel()
 * - How the classes are connected to each other ?  ->  A show has many seats
 *   (relationships like one-to-many)                   User makes multiple bookings
 * 
 * Example: The House Blueprint Analogy
 * - Mistake  : Building without a plan
 * - Solution : LLD (Blueprint first, then bricks)
 * - On the basis of this blueprint, Raju mistri builds the house
*/

/**
 * Why do we need LLD?
 * 1. Readable     : New devs understand it fast
 * 2. Extensible   : Add new features, break nothing
 * 3. Maintainable : Code is easy to modify and fix.
 * 4. Testable     : Code is easy to test.
 * 5. Reusable     : Reuse existing code in different places.
*/


/**
 * HLD vs LLD:
 * - There are two levels of design:
 * 
 *   a. HLD (High Level Design)
 *      - The big picture of the whole system.
 *      - Ex: City Map - Buildings, road connected
 * 
 *   b. LLD (Low Level Design)
 *      - The small details inside one part of that system.
 *      - Ex: Building Blueprint - Rooms, doors, kitchen layout
*/


/**
 * HLD vs LLD Side-by-Side:
 * 1. Question it answers
 *    - HLD: "What are the big parts and how do they talk?"
 *    - LLD: "How is the code inside one part written?"
 * 
 * 2. Talks about
 *    - HLD: Servers, databases, caches, load balancers, queues, APIs b/w services
 *    - LLD: Classes, interfaces, methods, objects, design patterns
 * 
 * 3. Focus
 *    - HLD: Scale, speed, availability (millions of users)
 *    - LLD: Clean code, easy to change and extend
 * 
 * 4. Output
 *    - HLD: Architecture diagram (boxes and arrows)
 *    - LLD: Class diagram + actual code
 * 
 * 5. Do you write code?
 *    - HLD: No. You draw a diagram and explain.
 *    - LLD: Yes. You write Java classes.
 * 
 * 6. Who usually does it
 *    - HLD: Senior Engineers, Architects
 *    - LLD: Every developer
 * 
 * 7. Example words
 *    - HLD: Sharding, replication, CDN, Kafka, Microservices
 *    - LLD: SOLID, Strategy Pattern, Singletone, Interface
*/


/**
 * HLD Example: BookMyShow
 * - User Service         : Login, Profile
 * - Movie Service        : Movies, Theaters, Show timings
 * - Booking Service      : Picking Seats, Holding Seats, Confirms
 * - Payment Service      : Talks to razorpay/bank
 * - Notification Service : Sends sms, emails, whatsapp tickets
 * 
 * HLD Toolkit:
 * - A database to stores everything, 
 * - A cache(like redis), 
 * - Load balancers,
 *   etc.
 * 
 * A big movie releases and 1 million users open the app at the same time.
 * How do we handle it?
 * 
 *                    +-------------------+
 *                    | Users (1 million) |
 *                    +-------------------+
 *                              |
 *                              V
 *                         +----------+
 * - Posters, trailers --> |   CDN    | (images/videos served from a server near the user)
 *                         +----------+
 *                              |
 *                              V
 *                       +--------------+
 *                       | Rate Limiter | (let users in a few thousand at a time)
 *                       +--------------+
 *                              |
 *                              V
 *                      +----------------+
 *                      |  Load Balancer | (spreads traffic across servers)
 *                      +----------------+
 *                              |
 *                              V
 *         +------------------------------------------+
 *         |  +----------+ +----------+ +----------+  |
 *         |  | Server-1 | | Server-2 | | Server-3 |  |
 *         |  +----------+ +----------+ +----------+  |
 *         +------------------------------------------+
 *           |                                      |
 *           V                                      V
 *    +-------------+                          +----------+
 *    | Redis Cache |                          | Database | (main + read replicas, split by city)
 *    +-------------+                          +----------+
 *           |
 *           V
 *   +---------------+      +----------------------+
 *   | Message Queue |----->| Notification Service |
 *   +---------------+      +----------------------+
*/


/**
 * LLD Example: BookMyShow (not designing, just demonstrating)
 * +-------------------+-------+-------------------------------------------+
 * |  Class            | Type  | What it is                                |
 * +-------------------+-------+-------------------------------------------+
 * | 1. SeatStatus     | enum  | AVAILABLE, LOCKED, BOOKED                 |
 * | 2. BookingStatus  | enum  | PENDING, CONFIRMED, CANCELLED             |
 * | 3. Movie          | class | name, duration                            |
 * | 4. User           | class | the person booking                        |
 * | 5. Seat           | class | seat number + its status                  |
 * | 6. Show           | class | one movie at one time, has many 'Seat s'  |
 * | 7. Booking        | class | one 'User', one 'Show', some 'Seat s'     |
 * | 8. BookingService | class | the manager that locks seats safely       |
 * | 9. Main           | class | runs the demo                             |
 * +-------------------+-------+-------------------------------------------+
*/


/**
 * Why LLD matters in Interviews?
 * - Most product companies and good startups have a round that test LLD.
 * - It has different name.
 * - They ask to design and implement systems like:
 *   a. Parking Lot
 *   b. Tic-Tac-Toe
 *   c. BookMyShow
 *   d. Splitwise
 *   e. Elevator
 *   f. Vending Machine
 *   g. LRU Cache
 *   h. Rate Limiter
 *   i. Logging Framework
 *   j. Food Delivery (Zomato/Swiggy)
 *   k. ATM
*/


/**
 * What Interviewer Checks?
 * 1. Requirement Gatherring
 *    - Did you ask questions before jumping to code?
 *    - Always clarify requirements first, means ask the interviewer questions
 * 
 * 2. Modelling: 
 *    - Did you pick the right classes and connect them properly?
 * 
 * 3. OOP & SOLID: 
 *    - Is each class doing one job? 
 *    - Are you using interfaces well?
 * 
 * 4. Design Patterns: 
 *    - Did you use the right pattern where it fits?
 *    - And not force one where it doesn't?
 * 
 * 5. Working Code:
 *    - Does the code actually run?
 * 
 * 6. Extensibility:
 *    - If they say "now add X", can your design handle it easily?
 * 
 * 7. Communication:
 *    - Can you explain why you made each choice?
*/


/**
 * How to read diagrams in LLD?
 * - LLD answers two questions about a system:
 *   a. What are the pieces, and how do they related? -> Class Diagram    (Structure)
 *   b. How do the pieces talk to get one job done?   -> Sequence Diagram (Behavior)
*/


/**
 * How to read class diagrams?
 * - We will draw many class diagrams later.
 * - Here is how to read them
 * 
 * 1. A class box 
 *    - A class is drawn as a box with 3 parts:
 *      +-----------------------------+
 *      |          Booking            |  <--- class name
 *      +-----------------------------+
 *      | - user: User                |  <--- fields (data)
 *      | - show: Show                |
 *      | - status: BookingStatus     |
 *      +-----------------------------+
 *      | + confirm(): void           |  <--- methods (actions)
 *      | + getStaus(): BookingStatus |
 *      +-----------------------------+
 *    - This box is exactly the 'Booking.java' file.
 * 
 * 2. Symbol before names
 *    + : public    (anyone can use it)            : public
 *    - : private   (only this class can use it)   : private
 *    # : protected (this class and child classes) : protected
 * 
 * 3. Interfaces and Abstract classes
 *    - An interface is marked '<<interface>>' above its name (like PaymentMethod).
 *    - An abstract class has its name in italics or marked '<<abstract>>'.
 * 
 * 4. Relationship Arrows (connections b/w classes)
 *    a. Inheritance 
 *       - Symbol : ─────▷ 
 *       - Name   : Inhertiance ("is-a")
 *       - Meaning: Child class extends parent
 *       - Example: Car is a Vehicle
 *
 *    b. Realization
 *       - Symbol :  - - - ▷ 
 *       - Name   : Implements
 *       - Meaning: Class implements an interface
 *       - Example: UpiPayment implements PaymentMethod
 *
 *    c. Association 
 *       - Symbol : ─────→ 
 *       - Name   : Association ("uses/knows")
 *       - Meaning: One class holds a reference to another
 *       - Example: Booking knows its User
 *
 *    d. Aggregation
 *       - Symbol : ─────◇ 
 *       - Name   : Aggregation ("has-a", weak)
 *       - Meaning: Parts can live without the whole
 *       - Example: Team has player s 
 *
 *    e. Composition
 *       - Symbol : ─────◆
 *       - Name   : Composition ("has-a", strong)
 *       - Meaning: Parts die with the whole
 *       - Example: Show has Seat s (seats are created inside Show)
 * 
 * 5. Numbers on Lines (Multiplicity)
 *    - 1          : Exactly one
 *    - 0..1       : Zero or one (Optional)
 *    - * or 0..*  : Zero or many
 *    - 1..*       : One or many
 *    - 2..5       : Minimum 2, maximum 5
 * 
 *    Example:
 *    - Show 1 ◆───── * Seat 
 *    - It means one show has many seats
 */


/**
 * Quick Recap:
 * 1. LLD = planning classes, methods, and their connections before coding.
 * 2. HLD = city map (servers, databases, scale, no code)
 * 3. HLD solves "1 million users" with load balancers, caches, CDN, sharding, and queues.
 * 4. LLD solves "two users, one seat" with seat states and "synchronized".
 * 5. We need LLD so code is easy to read, change, and extend
 *    (if-else payments vs one interface)
 * 6. In interviews, LLD and machine coding rounds check requirements, modelling,
 *    OOP, patterns, working code and extensibility.
 * 7. Class diagrams use boxes for classes and arrow for relationships.
*/