# Task-Manager-
This project is a **Java-based Task Manager (To-Do List)** application with a graphical user interface.  
It allows users to create, edit, delete, and manage tasks with advanced options like filtering, sorting, and reminders.  

## 📌 Features
- 📝 **Task Management**: Create, edit, delete, and mark tasks as completed or pending.  
- 📋 **Task List**: Display tasks in a dedicated GUI panel.  
- 🔎 **Filtering & Sorting**: Filter tasks by status (completed, pending, abandoned) and sort them by due date.  
- ⏰ **Reminders**: Add reminders for tasks (optional advanced feature).  
- 💾 **Import/Export**: Save and load task lists from files.  

## 🛠️ Project Structure
- **Interface `Tache`**: Defines methods for task management (create, edit, delete, mark as done).  
- **Abstract Class `ListeTaches`**: Provides base methods to manage a list of tasks.  
- **Class `TacheImpl`**: Implements `Tache`, represents a task with attributes (name, description, due date, status).  
- **Class `ListeTachesImpl`**: Extends `ListeTaches`, manages tasks using lists/arrays.  
- **Class `GestionnaireDeTachesGUI`**: GUI built with Swing / SWT / JavaFX for user interaction.  

## 🚀 Technologies Used
- **Java (OOP)** with **Abstract Classes & Interfaces**  
- **GUI Libraries**: Swing / SWT / JavaFX  
- **Data Structures**: Lists / Arrays for task management  

## 🎯 Learning Objectives
- Practice Object-Oriented Programming concepts (abstraction, interfaces, inheritance).  
- Implement task management features in Java.  
- Develop a GUI-based application for real-world usability.  
- Explore filtering, sorting, and persistence (import/export).  
