package Com.Many_to_Many_Mapping_pac._01_ProjectHibernate;

import java.util.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	Technology1 t1=new Technology1();
    	Technology1 t2=new Technology1();
    	Technology1 t3=new Technology1();
    	Technology1 t4=new Technology1();
    	
    	SoftwareEng1 s1=new SoftwareEng1();
    	SoftwareEng1 s2=new SoftwareEng1();
    	SoftwareEng1 s3=new SoftwareEng1();
    	
    	
    	List<Technology1> list1=new ArrayList<Technology1>();
    	list1.add(t1);
    	list1.add(t2);
    	
    	List<Technology1> list2=new ArrayList<Technology1>();
    	list2.add(t1);
    	list2.add(t2);
    	list2.add(t3);
    	list2.add(t4);
    	
    	List<Technology1> list3=new ArrayList<Technology1>();
    	list3.add(t1);
    	list3.add(t4);
    	
    	t1.setT_id(111 );
    	t1.setT_name("java");
    	
    	
    	t2.setT_id(222);
    	t2.setT_name("HTML");
    	
    	t3.setT_id(333);
    	t3.setT_name("CSS");
    	
    	t4.setT_id(444);
    	t4.setT_name("SQL");
    	
    
//    	List<Technology1> list1=new ArrayList<Technology1>();
//    	list1.add(t1);
//    	list1.add(t2);
//    	
//    	List<Technology1> list2=new ArrayList<Technology1>();
//    	list2.add(t1);
//    	list2.add(t2);
//    	list2.add(t3);
//    	list2.add(t4);
//    	
//    	List<Technology1> list3=new ArrayList<Technology1>();
//    	list3.add(t1);
//    	list3.add(t4);

    	s1.setId(1);
    	s1.setName("Samim");
    	s1.setAge(23);
    	s1.setTech(list1);
    	
    	s2.setId(2);
    	s2.setName("Sumon");
    	s2.setAge(24);
    	s2.setTech(list2);
    	
    	s3.setId(3);
    	s3.setName("Saman");
    	s3.setAge(25);
    	s3.setTech(list3);
    	
    	
    	
    	Configuration cfg=new Configuration();
    	cfg.configure();
    	SessionFactory factory=cfg.buildSessionFactory();
    	Session session=factory.openSession();
    	Transaction tr=session.beginTransaction();
    	
    	
    	
    	session.save(t1);
    	session.save(t2);
    	session.save(t3);
    	session.save(t4);
    	session.save(s1);
    	session.save(s2);
    	session.save(s3);
    	
    	tr.commit();
        System.out.println( "Hello World!" );
    }
}

