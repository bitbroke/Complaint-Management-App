# Crowd-Sourced Campus Complaint Management Application

This document outlines the Advanced Java Concepts utilized to build the Crowd-Sourced Campus Complaint Management App (VIT Bhopal Theme).

## 1. Core Architecture (OOP & JavaBeans)
**Concept:**
JavaBeans form the foundation of a highly-encapsulated, modular architecture. A JavaBean is a standard Java object that meets certain criteria (like having a public no-arg constructor, `Serializable` implementation, and getter/setter methods) to make it highly reusable and interoperable.

**Example in Application:**
`ComplaintBean.java`
```java
public class ComplaintBean implements Serializable {
    private String complaintId;
    private String title;
    private String description;
    ...
    public ComplaintBean() { } // No-arg constructor
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
```

**Explanation:**
The `ComplaintBean` class encapsulates the states relating to a campus complaint (title, category like "Electronics/Vitronix Lab", etc.). Following this OOP standard guarantees the internal state cannot be arbitrarily manipulated, preserving state integrity and making the list logic much cleaner. 

---

## 2. Data Persistence (Serialization)
**Concept:**
Object Serialization in Java allows us to convert the state of an object into a byte stream, which can then be saved to a file or sent over a network. Deserialization reconstructs the object from those bytes. This provides a way to persist data without linking to external databases.

**Example in Application:**
`ComplaintApp.java`
```java
private void saveComplaints() {
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("complaints.dat"))) {
        oos.writeObject(complaints);
    } // ...
}
```

**Explanation:**
When an event occurs—like submitting a new complaint or upvoting an existing one—the application triggers the `saveComplaints()` method using `ObjectOutputStream`. This serializes our `List<ComplaintBean>` directly into the `.dat` file, providing permanent data retention local to the application user footprint.

---

## 3. Graphical User Interface (JFC/AWT & Swing)
**Concept:**
Java Foundation Classes (JFC) provide an extensive framework for building graphical user interfaces. We specifically utilized Swing components alongside layout managers for structured layouts and applied the *Nimbus Look and Feel* to give it modern visuals instead of legacy boxes.

**Example in Application:**
`ComplaintApp.java`
```java
UIManager.setLookAndFeel(info.getClassName()); // Nimbus Styling
...
complaintTable = new JTable(tableModel); // The feed sorting complaints
categoryChoice = new JComboBox<>(new String[]{"General", "Hostel issues", "Electronics/Vitronix Lab"});
```

**Explanation:**
The GUI relies heavily on a `BorderLayout` containing `JTable` (the Main Dashboard resolving ticket lists), and `JPanel` sections encompassing AWT/Swing components such as `JTextField`, `JTextArea`, and `JComboBox`. The design ensures tickets are easy to interpret and interact with (e.g., viewing high-severity hardware issues rapidly). 

---

## 4. Event Handling
**Concept:**
Event Handling acts as the bridge connecting the graphical user interface to the back-end logic. By attaching an `ActionListener`, components become responsive to user interactions (like a mouse click), generating `ActionEvent` objects.

**Example in Application:**
`ComplaintApp.java`
```java
submitButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        submitComplaint(); // Processing ticket details
    }
});
```

**Explanation:**
When a student presses "Submit Complaint" or the "Upvote" button, the runtime triggers the overridden `actionPerformed()` method. The event acts on the state of the component (e.g., fetching text from inputs), injects a newly populated `ComplaintBean` into the data list, resets the GUI layout inputs, and calls `saveComplaints()`.

---

## 5. Multithreading
**Concept:**
Java Multithreading allows concurrent execution of multiple parts of a program. A background or "Daemon" thread allows programs to run constant polling, networking, or refresh loops without intercepting or freezing the primary Event Dispatch Thread (which handles GUI draws). 

**Example in Application:**
`ComplaintApp.java`
```java
Thread refresherThread = new Thread(new Runnable() {
    @Override
    public void run() {
        while (true) {
            Thread.sleep(10000); 
            // Load and refresh feed data
            updateTableData();
        }
    }
});
refresherThread.start();
```

**Explanation:**
A `Runnable` interface is implemented anonymously, housed inside a standard `Thread`. With a `Thread.sleep(10000)` acting as our poll-interval, it fetches the `complaints.dat` feed from the local storage every 10 seconds. This simulates a live, dynamic dashboard feed where multiple clients can append data seamlessly, without forcing the user to face visual stutter or "Not Responding" windows.
