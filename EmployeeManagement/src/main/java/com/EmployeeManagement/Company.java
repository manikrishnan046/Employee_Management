package com.EmployeeManagement;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
@Entity
public class Company {
	@Id
	private int comId;
	private String  comDept;
	private String ComLoc;
	@OneToMany
	@JoinColumn
	public List<Employee> elis= new ArrayList<Employee>();
	public List<Employee> getElis() {
		return elis;
	}
	public void setElis(List<Employee> elis) {
		this.elis = elis;
	}
	public int getComId() {
		return comId;
	}
	public void setComId(int comId) {
		this.comId = comId;
	}
	public String getComDept() {
		return comDept;
	}
	public void setComDept(String comDept) {
		this.comDept = comDept;
	}
	public String getComLoc() {
		return ComLoc;
	}
	public void setComLoc(String comLoc) {
		ComLoc = comLoc;
	}
	@Override
	public String toString() {
		return "Company [comId=" + comId + ", comDept=" + comDept + ", ComLoc=" + ComLoc + "]";
	}
}
