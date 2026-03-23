# Crowd-Sourced Campus Complaint Management Application

A comprehensive Java Swing-based desktop application that enables students and staff at VIT Bhopal to submit, track, and upvote campus-related complaints in a centralized platform. This project demonstrates advanced Java concepts including OOP, JavaBeans, serialization, GUI development, event handling, and multithreading.

## 📋 Table of Contents

- [Features](#features)
- [System Requirements](#system-requirements)
- [Project Structure](#project-structure)
- [Installation & Setup](#installation--setup)
- [How to Run](#how-to-run)
- [How to Use](#how-to-use)
- [Advanced Java Concepts](#advanced-java-concepts)
- [Architecture Overview](#architecture-overview)
- [File Descriptions](#file-descriptions)

---

## ✨ Features

- **Submit Complaints**: Users can submit new complaints with title, detailed description, and category
- **Browse Feed**: View all active complaints in a formatted table with relevant details
- **Upvote System**: Support complaints by upvoting them to prioritize important issues
- **Categorization**: Organize complaints by categories (General, Hostel, Electronics/Vitronix Lab, etc.)
- **Status Tracking**: Monitor complaint status (Open, In Progress, Resolved)
- **Data Persistence**: Complaints are automatically saved to a local file and persist across sessions
- **Auto-Refresh**: Background thread periodically updates the complaints feed
- **Sorting & Filtering**: View complaints sorted by popularity (upvotes) or other criteria
- **Modern UI**: Built with Swing and Nimbus Look and Feel for a contemporary user experience

---

## 💻 System Requirements

- **Java Development Kit (JDK)**: Version 8 or higher
- **Operating System**: Windows, macOS, or Linux
- **RAM**: Minimum 512 MB
- **Disk Space**: 10 MB (for application and data files)

---

## 📁 Project Structure

```
Advance_java_project/
├── ComplaintApp.java          # Main application GUI and logic
├── ComplaintBean.java         # Data model class (JavaBean)
├── complaints.dat             # Serialized complaints data (auto-generated)
├── description.md             # Technical documentation
└── README.md                  # This file
```

---

## 🚀 Installation & Setup

### Step 1: Verify Java Installation

Open PowerShell or Command Prompt and verify Java is installed:

```powershell
java -version
javac -version
```

Both commands should display their respective versions. If not, download and install the JDK from [oracle.com](https://www.oracle.com/java/technologies/downloads/).

### Step 2: Navigate to Project Directory

```powershell
cd "c:\Ankshit\Code Setup\Advance_java_project"
```

### Step 3: Compile Java Files

```powershell
javac ComplaintBean.java ComplaintApp.java
```

This generates `.class` files needed to run the application.

---

## ▶️ How to Run

### Quick Start

```powershell
java ComplaintApp
```

The application window will open automatically. A `complaints.dat` file will be created in the same directory to store all complaint data.

### Verify Compilation

If you get errors during compilation, ensure:
- Both `.java` files are in the same directory
- Java JDK (not JRE) is installed and in your system PATH
- No syntax errors in the source files

---

## 👥 How to Use

### Submitting a Complaint

1. **Enter Complaint Title**: Type a brief title in the "Complaint Title" field
2. **Add Description**: Provide detailed information in the "Detailed Description" text area
3. **Select Category**: Choose the relevant category from the dropdown:
   - **General**: Miscellaneous complaints
   - **Hostel**: Hostel-related issues
   - **Electronics/Vitronix Lab**: Lab equipment or facility issues
4. **Click "Submit Complaint"**: Your complaint is saved and appears in the feed

### Viewing Complaints

- **Complaints Table**: Displays all submitted complaints with columns:
  - **ID**: Unique identifier
  - **Title**: Complaint title
  - **Category**: Category classification
  - **Upvotes**: Number of upvotes received
  - **Status**: Current status (Open, In Progress, Resolved)

### Upvoting Complaints

1. **Select a Complaint**: Click on a row in the complaints table
2. **Click "👍 Upvote Selected Complaint"**: The upvote count increases
3. **Track Priority**: Complaints with more upvotes appear higher in the list (sorted by popularity)

### Data Persistence

- All complaints are automatically saved to `complaints.dat` after each action
- When you restart the application, all previous complaints are restored

---

## 🎓 Advanced Java Concepts

This project demonstrates five key advanced Java concepts:

### 1. **Core Architecture (OOP & JavaBeans)**
The `ComplaintBean` class adheres to the JavaBean component model:
- **Encapsulation**: Private fields with public getter/setter methods
- **Serializable**: Implements `java.io.Serializable` for data persistence
- **No-Arg Constructor**: Required by JavaBean standard
- **Property Methods**: Follows naming conventions (get/set prefix)

**Benefit**: Promotes code reusability, modularity, and interoperability with Java frameworks.

### 2. **Data Persistence (Serialization)**
Object serialization converts Java objects to byte streams for file storage:
- **Save**: `ObjectOutputStream` writes complaint objects to `.dat` file
- **Load**: `ObjectInputStream` reconstructs objects from stored bytes
- **No Database**: Eliminates need for external database setup

**Benefit**: Simple, built-in way to persist application state without external dependencies.

### 3. **Graphical User Interface (JFC/AWT & Swing)**
Built using Java's `javax.swing` framework:
- **Components**: JFrame, JTable, JButton, JTextField, JTextArea, JComboBox
- **Layout Managers**: BorderLayout, GridBagLayout for structured UI
- **Look and Feel**: Nimbus theme for modern appearance
- **Table Display**: DefaultTableModel with JTable for dynamic complaint listing

**Benefit**: Cross-platform GUI library enabling rich user interactions.

### 4. **Event Handling (Listener Pattern)**
Responsive user interactions through ActionListener:
- **Upvote Button**: Triggers upvote logic via ActionListener
- **Event-Driven**: Application responds to user actions in real-time
- **Callback Pattern**: Listeners define custom behavior for UI events

**Benefit**: Decouples UI events from application logic for clean, maintainable code.

### 5. **Multithreading**
Background thread continuously refreshes the complaints feed:
- **Background Refresher**: Separate thread updates table data periodically
- **Thread Safety**: Careful handling of shared data between threads
- **Responsive UI**: Main thread stays responsive while background task runs
- **Auto-Refresh**: Users see new complaints and upvotes without manual refresh

**Benefit**: Improves user experience with real-time updates without freezing the interface.

---

## 🏗️ Architecture Overview

```
┌─────────────────────────────────────────────────────┐
│         ComplaintApp (JFrame - GUI Layer)          │
├─────────────────────────────────────────────────────┤
│  • initUI() - Sets up UI components                │
│  • Event Handlers - Button clicks, selections      │
│  • Table Management - Display & updates            │
│  • Multithreading - Background refresh thread      │
├─────────────────────────────────────────────────────┤
│              ComplaintBean (Data Layer)             │
├─────────────────────────────────────────────────────┤
│  • Properties: ID, Title, Description, Category    │
│  • Getters & Setters for encapsulation            │
│  • Serializable for data persistence              │
├─────────────────────────────────────────────────────┤
│         Persistence Layer (File I/O)               │
├─────────────────────────────────────────────────────┤
│  • ObjectInputStream - Load complaints.dat         │
│  • ObjectOutputStream - Save complaints.dat        │
│  • File Operations - Read/write complaint data     │
└─────────────────────────────────────────────────────┘
```

---

## 📄 File Descriptions

### ComplaintApp.java
**Main Application Class**
- Entry point for the application
- Contains GUI setup and layout management
- Implements event listeners for user interactions
- Manages data loading/saving
- Implements background refresher thread
- Lines: ~300+ lines of Swing GUI code

**Key Methods**:
- `ComplaintApp()` - Constructor initializing GUI
- `initUI()` - Sets up all UI components
- `submitComplaint()` - Adds new complaint to list
- `upvoteComplaint()` - Increases upvote count
- `saveComplaints()` - Persists data to file
- `loadComplaints()` - Reads data from file
- `startBackgroundRefresher()` - Launches refresh thread
- `updateTableData()` - Updates table display

### ComplaintBean.java
**Data Model Class (JavaBean)**
- Represents a single complaint object
- Implements Serializable interface for persistence
- Contains private properties with public accessors
- Provides both no-arg and parameterized constructors

**Properties**:
- `complaintId` - Unique identifier (UUID)
- `title` - Brief complaint title
- `description` - Detailed complaint information
- `category` - Complaint category
- `status` - Current status (Open/In Progress/Resolved)
- `upvoteCount` - Number of upvotes

### complaints.dat
**Data Persistence File** (Auto-generated on first run)
- Binary file containing serialized complaint objects
- Created automatically when first complaint is submitted
- Updated after every action (submit, upvote)
- Restores data when application is restarted

### description.md
**Technical Documentation**
- Detailed explanation of advanced Java concepts used
- Code examples from the application
- Architecture and design patterns
- Educational resource for learning

---

## 🔧 Troubleshooting

| Issue | Solution |
|-------|----------|
| `javac: command not found` | Install JDK and add to PATH environment variable |
| `ClassNotFoundException` | Ensure both `.class` files are in same directory |
| `File not found: complaints.dat` | Normal - file is created on first complaint submission |
| `UI doesn't appear` | Ensure no firewall blocks Java; try running as administrator |
| `Compilation errors` | Check Java version compatibility (JDK 8+) |

---

## 📚 Learning Resources

- [Oracle JavaBeans Tutorial](https://docs.oracle.com/javase/tutorial/javabeans/)
- [Java Serialization Guide](https://docs.oracle.com/javase/tutorial/jndi/objects/ser.html)
- [Swing UI Toolkit](https://docs.oracle.com/javase/tutorial/uiswing/)
- [Java Multithreading](https://docs.oracle.com/javase/tutorial/essential/concurrency/)
- [Event Handling in Swing](https://docs.oracle.com/javase/tutorial/uiswing/events/)

---

## 📝 License

This project is created for educational purposes at VIT Bhopal to demonstrate advanced Java concepts.

---

## 👨‍💻 Development Notes

- **IDE Recommendation**: IntelliJ IDEA, Eclipse, or VS Code with Java Extension Pack
- **Build Tools**: Can be extended to use Maven or Gradle for larger projects
- **Future Enhancements**: Database integration, networking, cloud sync, user authentication
- **Code Style**: Follows Java naming conventions and documentation standards

---

## ❓ FAQ

**Q: Can I run this on Mac/Linux?**
A: Yes! This is cross-platform. Use the same commands in Terminal instead of PowerShell.

**Q: Where is data stored?**
A: In `complaints.dat` file in the same directory as the Java files.

**Q: Can I modify the complaint after submitting?**
A: Currently, no. You can enhance this feature by adding an edit button.

**Q: What happens if I delete complaints.dat?**
A: All complaint data is lost. The app will start fresh on next run.

**Q: How can I extend this application?**
A: Add features like database storage, authentication, email notifications, or REST API endpoints.

---

## 🎯 Getting Started

Ready to run the application? Follow these quick steps:

```powershell
# 1. Navigate to project directory
cd "c:\Ankshit\Code Setup\Advance_java_project"

# 2. Compile the code
javac ComplaintBean.java ComplaintApp.java

# 3. Run the application
java ComplaintApp

# 4. Start submitting complaints!
```

---

**Last Updated**: March 2026  
**Version**: 1.0  
**Status**: Production Ready
