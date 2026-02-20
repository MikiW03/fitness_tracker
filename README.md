# Fitness Tracker

## Project Overview
Fitness Tracker is a desktop application built with Java that helps users track their fitness workouts, log training sessions, and set training goals. The application features a Graphical User Interface (GUI) for easy interaction.

## Architecture
The project follows the **Model-View-Controller (MVC)** design pattern, which separates the application logic into three interconnected components:
- **Model** (`src/main/java/model/`): Contains the core business logic and entities used to represent the data, such as `Workout`, `Exercise`, `TrainingSession`, and `TrainingGoal`.
- **View** (`src/main/java/view/`): Implements the Graphical User Interface (GUI) using Java Swing. `FitnessTrackerView.java` defines all the layouts, fields, and buttons.
- **Controller** (`src/main/java/controller/`): The `FitnessTrackerController.java` acts as an intermediary, handling user inputs from the view, interacting with the model, and updating the view appropriately.

## Technologies & Libraries
- **Java 21**: Core programming language.
- **Maven**: Used for project management and builds.
- **Java Swing**: Standard Java library used for building the GUI.

## Structural Overview
- `Main.java` - Application entry point.
- `FitnessTrackerController.java` - Handles action listeners for adding workouts, sessions, and goals.
- `FitnessTrackerView.java` - The main application window containing list areas and text fields.
- `Workout.java`, `Exercise.java`, `TrainingSession.java`, `TrainingGoal.java` - Data model classes to hold respective fitness information.

## How to Build and Run

### Prerequisites
Make sure you have [Java Development Kit (JDK) 21+](https://www.oracle.com/java/technologies/downloads/) and [Maven](https://maven.apache.org/download.cgi) installed and added to your system's PATH.

### Using Maven (Command Line)
1. **Build** the project:
   ```sh
   mvn clean compile
   ```
2. **Run** the application via the Exec Maven Plugin:
   ```sh
   mvn exec:java -Dexec.mainClass="Main"
   ```

### Using an IDE
1. Open the project in your preferred IDE (e.g., IntelliJ IDEA, Eclipse, VS Code).
2. Allow the IDE to import the project configuration from `pom.xml`.
3. Locate the `Main` class in `src/main/java/Main.java`.
4. Click **Run** on the `main` method.
