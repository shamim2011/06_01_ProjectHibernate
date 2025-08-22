package Com.Many_to_Many_Mapping_pac._01_ProjectHibernate;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Technology1 {
	@Id
	int t_id;
	String t_name;
	public Technology1() {
		super();
		
	}
	public Technology1(int t_id, String t_name) {
		super();
		this.t_id = t_id;
		this.t_name = t_name;
	}
	public int getT_id() {
		return t_id;
	}
	public void setT_id(int t_id) {
		this.t_id = t_id;
	}
	public String getT_name() {
		return t_name;
	}
	public void setT_name(String t_name) {
		this.t_name = t_name;
	}
	@Override
	public String toString() {
		return "Technology1 [t_id=" + t_id + ", t_name=" + t_name + "]";
	}
	
}
