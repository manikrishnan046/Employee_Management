package com.EmployeeManagement;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
@Entity
public class Employee {
	@Id
	private int EmpId;
	private String EmpName;
	private int EmpSal;
	
	@ManyToOne
	@JoinColumn(name="elis_comId")
	private Company company;

	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	public int getEmpId() {
		return EmpId;
	}
	public void setEmpId(int empId) {
		EmpId = empId;
	}
	public String getEmpName() {
		return EmpName;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	public int getEmpSal() {
		return EmpSal;
	}
	public void setEmpSal(int empSal) {
		EmpSal = empSal;
	}
	
//	List<Department> lis= new ArrayList<Department>();
//	public List<Department> getLis() {
//		return lis;
//	}
//	public void setLis(List<Department> lis) {
//		this.lis = lis;
//	}
	@Override
	public String toString() {
		return "Employee [EmpId=" + EmpId + ", EmpName=" + EmpName + ", EmpSal=" + EmpSal + "]";
	}


}
