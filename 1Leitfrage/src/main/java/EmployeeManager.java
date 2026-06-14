import java.util.List;

public class EmployeeManager extends Employee {

  private Salary baseSalary;
  private List<EmployeeId> manages;

  public EmployeeManager(EmployeeId id, Database db) {
    super(id, db);
    baseSalary = db.fetchBaseSalaryFor(id);
    manages = db.fetchSubordinatesFor(id);
  }

  @Override
  public Salary computeSalary() {

    return baseSalary.addManagementBonus(manages.size());

  }
}
