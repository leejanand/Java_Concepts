package important_programs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListtoMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <Student> students = new ArrayList<>();
		students.add(new Student(1,"Leej"));
		students.add(new Student(2,"Arun"));
		students.add(new Student(3,"Rapun"));
		students.add(new Student(4,"Prakash"));
		
		//students.forEach(item->System.out.println(item));
			
			Map<Integer, Student> studentmap = new HashMap<>();
			studentmap = students.stream().collect(Collectors.toMap(Student::getId, Student->Student));
			System.out.println(studentmap);
		}
	}


// student demo

class Student
{
	int id;
	String name;
	
	
	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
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


	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
}