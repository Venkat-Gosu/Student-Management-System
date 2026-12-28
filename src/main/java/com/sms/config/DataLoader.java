package com.sms.config;
import com.sms.entity.*;
import com.sms.repository.*;
import com.sms.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataLoader {
    @Bean CommandLineRunner seed(StudentRepository students, SubjectRepository subjects, StudentService service) {
        return args -> {
            if (students.count() > 0 || subjects.count() > 0) return;
            String[][] subs = {{"CS301", "Data Structures", "4"}, {"CS302", "Database Systems", "4"}, {"CS303", "Operating Systems", "3"}, {"MA301", "Discrete Mathematics", "3"}};
            for (String[] x : subs) {
                Subject s = new Subject(); s.setCode(x[0]); s.setName(x[1]); s.setCredits(Integer.valueOf(x[2])); subjects.save(s);
            }
            String[][] people = {{"Aarav Sharma", "Male", "CSE", "B.Tech", "3"}, {"Diya Reddy", "Female", "ECE", "B.Tech", "2"},
                    {"Kiran Kumar", "Male", "CSE", "B.Tech", "3"}, {"Meera Nair", "Female", "IT", "B.Tech", "4"}, {"Rahul Das", "Male", "MBA", "MBA", "1"}};
            List<Subject> all = subjects.findAll();
            for (int i = 0; i < people.length; i++) {
                String[] p = people[i];
                Student s = new Student();
                s.setRollNumber("STU00" + (i + 1)); s.setFullName(p[0]); s.setEmail("student" + (i + 1) + "@example.com");
                s.setPhone("900000000" + i); s.setGender(p[1]); s.setDob(LocalDate.of(2005, i + 1, 10));
                s.setDepartment(p[2]); s.setCourse(p[3]); s.setYearOfStudy(Integer.valueOf(p[4])); s.setAddress("Visakhapatnam, Andhra Pradesh");
                students.save(s);
                for (int j = 0; j < all.size(); j++) service.saveMark(s.getId(), all.get(j).getId(), 58 + (i * 7 + j * 9) % 40);
            }
        };
    }
}
