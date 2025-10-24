# Java Notes App

A simple, console-based Java application for managing personal text notes. This app allows users to add new notes, view all existing notes, and persists data to a local file, ensuring your notes are saved even after the application closes.

## Features

*   **Add Note:** Write and save new notes to `notes.txt`.
*   **View Notes:** Display all stored notes from `notes.txt`.
*   **Data Persistence:** Notes are automatically saved to and loaded from `notes.txt`.
*   **User-Friendly Interface:** Simple menu-driven navigation.
*   **Robust Input Handling:** Catches invalid numerical input and prevents empty notes.
*   **Exit Confirmation:** Prompts for confirmation before exiting the application.

## How to Run

1.  **Clone the repository (or save the `NotesApp.java` file):**
    ```bash
    git clone https://github.com/your-username/java-notes-app.git
    cd java-notes-app
    ```
2.  **Compile the Java code:**
    ```bash
    javac NotesApp.java
    ```
3.  **Execute the application:**
    ```bash
    java NotesApp
    ```
    The application will then run in your terminal, and a `notes.txt` file will be created in the same directory to store your notes.

## Project Files

*   `NotesApp.java`: The main source code file containing all the application logic for managing notes and handling file I/O.
*   `notes.txt`: (Generated upon first use) The text file where all your notes are stored.

## Technologies Used

*   Java

## Contributing

Suggestions and improvements are welcome! Feel free to fork the repository and submit pull requests.

## License

This project is open-source and available under the [MIT License](LICENSE).
