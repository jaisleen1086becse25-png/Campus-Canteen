# Campus Canteen – Pre-Order and Queue Management System

A console-based Java project suitable for a 3rd-semester Computer Science project. It demonstrates OOP, collections, loops, conditionals, enums, input validation, and basic business logic.

## Features

### Student
- Browse the daily menu and prices.
- Place an order with multiple food items and quantities.
- Receive a unique pickup token and bill.
- Cancel an order while its status is `PLACED`.
- Track order status, queue position, and estimated waiting time.

### Admin
- Login using a demo PIN.
- View all orders.
- Move orders through `PLACED → PREPARING → READY → PICKED_UP`.
- View today's non-cancelled order count and sales total.
- Mark menu items available or unavailable.

## Requirements
- JDK 17 or newer (the source uses modern switch expressions).
- Any Java IDE, such as IntelliJ IDEA, Eclipse, or VS Code with the Java extensions.

## Run in VS Code / terminal

Open the `CampusCanteen` folder in VS Code. Open a terminal in that folder and run:

### Windows
```bat
javac -d out src\campuscanteen\*.java
java -cp out campuscanteen.Main
```

### macOS / Linux
```bash
javac -d out src/campuscanteen/*.java
java -cp out campuscanteen.Main
```

Alternatively, open `src/campuscanteen/Main.java` in a Java IDE and run its `main` method.

## Demo admin PIN
`1234`

Change `ADMIN_PIN` in `Main.java` before your project demonstration if required.

## Important project scope / limitations
- This version stores data in memory. Orders and menu availability reset when the application closes.
- Queue waiting time is an illustrative estimate of 5 minutes per order ahead; actual kitchen times can vary.
- Sales analytics are calculated from orders created during the current application session and current date.
- This is a local console application, not a deployed multi-user system.
- For a next version, add MySQL persistence with JDBC, student registration, and proper authentication.

## OOP concepts demonstrated
- **Encapsulation:** fields are private in domain classes, with controlled access through methods.
- **Classes and objects:** `MenuItem`, `OrderItem`, `Order`, and `CanteenSystem`.
- **Constructors:** initialize menu items and orders.
- **Composition:** an `Order` contains a list of `OrderItem` objects.
- **Enum:** `OrderStatus` represents valid order states.
- **Collections:** `ArrayList` stores menu items and orders.
- **Exception handling:** invalid numeric input is handled using `try/catch`.

## Suggested test flow
1. Start the application and select Student.
2. Browse the menu and place an order for two items.
3. Note the pickup token.
4. Track the order.
5. Return to the main menu and login as Admin (PIN `1234`).
6. View orders and update the order status to PREPARING, then READY.
7. Return to Student and track the order again.
8. Check today's sales analytics.
9. Test cancellation with a newly placed order before updating its status.
