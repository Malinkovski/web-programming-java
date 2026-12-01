
package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {

    private final InstructorRepository instructorRepository;
    private final WorkshopRepository workshopRepository;

    public DataHolder(InstructorRepository instructorRepository,
                      WorkshopRepository workshopRepository) {
        this.instructorRepository = instructorRepository;
        this.workshopRepository = workshopRepository;
    }

    @PostConstruct
    public void init() {

        if (instructorRepository.count() == 0) {
            instructorRepository.saveAll(List.of(
                    new Instructor(null, "John", "Smith", "john@example.com", "Programming", new ArrayList<>()),
                    new Instructor(null, "Jane", "Doe", "jane@example.com", "Design", new ArrayList<>()),
                    new Instructor(null, "Michael", "Brown", "michael@example.com", "Technology", new ArrayList<>())
            ));
        }

        if (workshopRepository.count() == 0) {
            List<Instructor> instructors = instructorRepository.findAll();

            workshopRepository.saveAll(List.of(
                    new Workshop(null, "Java Basics", "Programming", 1500, 20, instructors.get(0), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "Spring Boot", "Programming", 2000, 15, instructors.get(1), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "Web Development", "Development", 1800, 10, instructors.get(2), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "React Workshop", "Frontend", 1700, 12, instructors.get(0), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "Database Design", "Database", 1200, 0, instructors.get(1), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "Python Basics", "Programming", 1400, 18, instructors.get(2), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "UI/UX Design", "Design", 1600, 14, instructors.get(0), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "HTML and CSS", "Frontend", 1000, 25, instructors.get(1), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "JavaScript", "Programming", 1900, 16, instructors.get(2), new ArrayList<>(), new ArrayList<>()),
                    new Workshop(null, "Cloud Computing", "Technology", 2200, 8, instructors.get(0), new ArrayList<>(), new ArrayList<>())
            ));
        }
    }
}
