package adapters;

import adaptees.LibrarySystem;

public class LibrarySystemAdapter implements SchoolManagementApp {
    private LibrarySystem librarySystem;
    public LibrarySystemAdapter(LibrarySystem librarySystem) {
        this.librarySystem = librarySystem;
    }

    @Override
    public void IntegrateSystem() {
        librarySystem.manageBooks();
    }
}
