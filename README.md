# Java Desktop WordPad (My Mini WordPad v1)

A responsive, lightweight, desktop-based text editor application built from scratch using **Core Java**, utilizing native graphical user interface (GUI) libraries and event-driven computing architectures.

---

## 👤 Developer Profile
- **Name:** Vaibhav Mishra
- **Registration Number:** 23BCE10616
- **Target Opening:** Cognizant Digital Nurture 5.0 (Java FSE Track)

---

## 🚀 Core Features
- **File Management API:** Seamlessly creates, opens, reads, and saves text files locally using optimized Java character stream buffers (`BufferedReader` / `BufferedWriter`).
- **Custom File Extension Integration:** Contains a localized validation routine that checks file paths during save parameters and automatically enforces a unique custom extension format (`.vaibhavm`).
- **Interactive UI Formatting:** Integrates a native `JColorChooser` dialog providing full RGB canvas customization alongside runtime font resizing windows.
- **Dynamic State Control (Dark Theme):** Features a boolean-controlled structural theme toggler (`isDarkMode`) that re-renders workspace background, foreground, and mouse cursor color layouts dynamically.
- **Robust Exception Handling:** Built-in validation blocks (`try-catch-finally`) to prevent crashes during anomalous runtime File I/O anomalies or input transformations.

---

## 🛠️ Technical Stack
- **Language:** Java (JDK 8 or above)
- **GUI Framework:** Java Swing (`JFrame`, `JTextArea`, `JMenuBar`, `JScrollPane`)
- **Graphics Framework:** Java AWT (`Color`, `Font`, `FlowLayout`, `ActionEvent`)
- **IO Utilities:** Native Java I/O (`File`, `FileReader`, `FileWriter`, `BufferedReader`, `BufferedWriter`)

---

## 📂 Project Architecture

The codebase implements standard Object-Oriented design principles and tracks workflows via a centralized event listener:

1. **Initialization Layer:** The main window leverages `SwingUtilities.invokeLater` to mount UI rendering components safely onto the Event Dispatch Thread (EDT).
2. **Layout & Structuring:** Implements custom components with empty padding alignments, multi-axis menu architectures, and high-contrast styling boundaries.
3. **Event Interception Switch:** Implements `ActionListener` and translates layout actions inside an overridden `actionPerformed()` control routine to cleanly delegate process workflows.

---

## 💻 How To Run Locally

1. Ensure you have the Java Development Kit (JDK) installed on your system.
2. Clone this repository or download the source code file:
   ```bash
   git clone [https://github.com/YOUR_USERNAME/Java-Desktop-Wordpad.git](https://github.com/YOUR_USERNAME/Java-Desktop-Wordpad.git)
