import java.util.List;

public class Database {
  Salary fetchBaseSalaryFor(EmployeeId id){
    return new Salary();
  }
  List<EmployeeId> fetchSubordinatesFor(EmployeeId id){
    return List.of();
  }
}
