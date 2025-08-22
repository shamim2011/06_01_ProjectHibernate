package Com.Many_to_Many_Mapping_pac._01_ProjectHibernate;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;



@Entity
public class SoftwareEng1 {
	@Id
	int id;
	String name;
	int age;
	@ManyToMany
	List<Technology1> tech;
	public SoftwareEng1() {
		super();
		// TODO Auto-generated constructor stub
	}
	public SoftwareEng1(int id, String name, int age, List<Technology1> tech) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.tech = tech;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public List<Technology1> getTech() {
		return tech;
	}
	public void setTech(List<Technology1> tech) {
		this.tech = tech;
	}
	@Override
	public String toString() {
		return "SoftwareEng1 [id=" + id + ", name=" + name + ", age=" + age + ", tech=" + tech + "]";
	}
}
