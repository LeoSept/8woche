import java.util.ArrayList;
import java.util.List;

public class Employee {
  private EmployeeId id;
  private Salary baseSalary;

  public Employee(EmployeeId id, Database db) {
    this.id = id;
    this.baseSalary = db.fetchBaseSalaryFor(id);
    List<Integer> ml= List.of(1,2,3);
    ml.remove(1);
  }

  public Salary computeSalary() {
      return baseSalary;
  }
}