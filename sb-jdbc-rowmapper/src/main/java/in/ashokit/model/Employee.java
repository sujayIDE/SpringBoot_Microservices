package in.ashokit.model;

public class Employee {
    private int empno;
    private String ename;
    private int salary;
    private String department;

  /*  public Employee(int empno, String ename, int salary, String department) {
        this.empno = empno;
        this.ename = ename;
        this.salary = salary;
        this.department = department;
    }*/

    public int getEmpno() {
        return empno;
    }

    public void setEmpno(int empno) {
        this.empno = empno;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empno=" + empno +
                ", ename='" + ename + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}
