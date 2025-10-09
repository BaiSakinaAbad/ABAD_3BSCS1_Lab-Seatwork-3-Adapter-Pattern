import adaptees.*;
import adapters.*;

public class SchoolSystemApp {
    public static void main(String[] args) {
        // create instances
        AttendanceSystem attendanceSystem = new AttendanceSystem();
        GradingSystem gradingSystem = new GradingSystem();
        LibrarySystem librarySystem = new LibrarySystem();

        // adapters
        SchoolManagementApp attendanceSystemAdapter = new AttendanceSystemAdapter(attendanceSystem);
        SchoolManagementApp librarySystemAdapter = new GradingSystemAdapter(gradingSystem);
        SchoolManagementApp gradingSystemAdapter = new LibrarySystemAdapter(librarySystem);

        //
        attendanceSystemAdapter.IntegrateSystem();
        librarySystemAdapter.IntegrateSystem();
        gradingSystemAdapter.IntegrateSystem();
    }
}
