package adapters;

import adaptees.GradingSystem;

public class GradingSystemAdapter implements SchoolManagementApp {
    private GradingSystem gradingSystem;

    public GradingSystemAdapter(GradingSystem gradingSystem) {
        this.gradingSystem = gradingSystem;
    }

    @Override
    public void IntegrateSystem() {
        gradingSystem.recordGrades();
    }
}
