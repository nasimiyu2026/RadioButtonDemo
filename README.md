# RadioButtonDemo

A simple Java SE Swing application built with Maven. It uses five radio
buttons to let the user choose which kind of pet is displayed. When a
selection is made, the corresponding image is shown and a message box
confirms the choice.

## Features

- Five radio buttons: Bird, Cat, Dog, Rabbit, Pig (Pig selected by default)
- Displays the matching pet image when a radio button is selected
- Shows a message box confirming the current selection

## Project Structure

```
src/
 └── main/
     ├── java/
     │   └── com/radiobuttons/demo/
     │       ├── Demo.java              # main entry point
     │       └── RadioButtonDemo.java   # GUI (JFrame)
     └── resources/
         └── images/
             └── animals/
                 ├── bird.png
                 ├── cat.png
                 ├── dog.png
                 ├── rabbit.png
                 └── pig.png
pom.xml
```

## Requirements

- Java 17+
- Maven 3.6+

## How to Run

Build and run with Maven:

```bash
mvn clean package
java -jar target/RadioButtonDemo.jar
```

Or run `Demo.java` directly from your IDE (NetBeans, IntelliJ, Eclipse, etc.).

## Notes

- Images must be named exactly `bird.png`, `cat.png`, `dog.png`,
  `rabbit.png`, and `pig.png`, and placed under
  `src/main/resources/images/animals/`.
- If an image is missing, the app displays "Image not found" instead of
  crashing.

## Author

Rodah Nasimiyu
