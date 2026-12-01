package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InstructorRepository extends JpaRepository {

    List findAllByNameOrSurname(
            String name, String surname
    );
}