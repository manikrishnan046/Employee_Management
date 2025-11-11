package com.EmployeeManagement;
import java.util.Arrays;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class EmployeeApp {

//				Configuration con = new Configuration();
//				con.configure()
//				.addAnnotatedClass(Employee.class)
//				.addAnnotatedClass(Company.class);
//				
//				System.out.println("ui");
//				
//				SessionFactory sf = con.buildSessionFactory();
//				Session se = sf.openSession();
//				Transaction tr = se.beginTransaction();
//				
//				se.save(e1);
//				se.save(e2);
//				se.save(e3);
//				
//				se.save(c1);
//				se.save(c2);
//				
//				System.out.println("op");
//				
//				
//				tr.commit();
//				se.close();
//				
//				
//				
//			}

	public static void main(String[] args) {

		Employee e1 = new Employee();
		e1.setEmpName("ZOHO");
		e1.setEmpId(203);
		e1.setEmpSal(400000);

		Company c1 = new Company();
		c1.setComDept("SOFTWARE DEVELOP");
		c1.setComId(244);
		c1.setComLoc("CHENNAI");

		Configuration con = new Configuration().configure().addAnnotatedClass(Employee.class)
				.addAnnotatedClass(Company.class);
		SessionFactory sf = con.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction();

		session.save(e1);
		session.save(c1);

		Query<Employee> que = session.createQuery(
				"from Employee e where e.company.comId=" + "(select c.comId from Company c where c.comDept='Dev')");

		List<Employee> emp = que.list();
		for (Employee ee : emp) {
			System.out.println(ee);

			trans.commit();
			session.close();
		}

	}

}
