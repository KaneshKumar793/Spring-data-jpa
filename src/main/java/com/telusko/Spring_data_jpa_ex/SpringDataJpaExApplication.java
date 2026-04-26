package com.telusko.Spring_data_jpa_ex;

import com.telusko.Spring_data_jpa_ex.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaExApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaExApplication.class, args);
		StudentRepo repo = context.getBean(StudentRepo.class);
		/*

        initial value
		Student s1 = context.getBean(Student.class);
		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);

		s1.setRollNo(101);
		s1.setName("Kanesh");
		s1.setMarks(91);

		s2.setRollNo(102);
		s2.setName("Rohit");
		s2.setMarks(100);

		s3.setRollNo(103);
		s3.setName("Narender");
		s3.setMarks(74);


		repo.save(s1);
		repo.save(s2);
		repo.save(s3);

    */

		// to get all record from databse
		//System.out.println(repo.findAll());

		// to count the number of rows
		//System.out.println(repo.count());

		// Get by ID any row form Db u want
		//System.out.println(repo.findById(101));

		//jave 8 feature
		//Optional<Student> s = repo.findById(103);
		// System.out.println(s.orElse(new Student()));


		//if record is there in db give me that other wise give student object with defalut value (0)

	   //	System.out.println(repo.findByName("Kanesh"));

		//System.out.println(repo.findByMarks(74));

		//System.out.println(repo.findByMarksGreaterThan(74));


		// update --> just chnge value  and save it like:
	 /*	s1.setRollNo(101);
		s1.setName("Kanesh");
		s1.setMarks(91);


		Student s1 = context.getBean(Student.class);
       // marks changes
		s1.setRollNo(101);
		s1.setName("Kanesh");
		s1.setMarks(96);

		repo.save(s1);
		*/
		// delete obj 3


		Student s3 = context.getBean(Student.class);
		s3.setRollNo(103);
		s3.setName("Narender");
		s3.setMarks(74);
		repo.delete(s3);





	}

}
