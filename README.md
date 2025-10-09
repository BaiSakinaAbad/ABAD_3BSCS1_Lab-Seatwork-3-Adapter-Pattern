# ABAD_3BSCS1_Lab-Seatwork-3-Adapter-Pattern
   Integrating Different School Systems into a Unified School Management Application
You are developing a school management application that helps administrators manage various school systems such as attendance, grading, and library management. Each system has different interfaces and methods. To ensure compatibility and seamless integration, you need to create adapters for different systems to allow them to connect to the unified school management application.

Adaptee Objects:

    adaptees.AttendanceSystem - Represents an attendance tracking system that needs to be integrated. It has the markAttendance() method.
    adaptees.GradingSystem - Represents a grading system that requires integration. It has the recordGrades() method.
    adaptees.LibrarySystem - Represents a library management system that needs to be integrated. It has the manageBooks() method.

Target Object:

    adapters.SchoolManagementApp - Represents a unified school management application with a common interface for integrating systems. It defines the integrateSystem() method as the target method.

Adapter Objects:

    adapters.AttendanceSystemAdapter - An adapter for integrating the attendance system into the school management application. It adapts the adaptees.AttendanceSystem to the adapters.SchoolManagementApp interface, translating integrateSystem() to markAttendance().
    adapters.GradingSystemAdapter - An adapter for integrating the grading system into the school management application. It adapts the adaptees.GradingSystem to the adapters.SchoolManagementApp interface, translating integrateSystem() to recordGrades().
    adapters.LibrarySystemAdapter - An adapter for integrating the library management system into the school management application. It adapts the adaptees.LibrarySystem to the adapters.SchoolManagementApp interface, translating integrateSystem() to manageBooks().


<img src="https://github.com/BaiSakinaAbad/ABAD_3BSCS1_Lab-Seatwork-3-Adapter-Pattern/blob/main/UML%20CLASS%20DIAGRAM%20SW.png?raw=true" 
     alt="UML Class Diagram" 
     width="800">
