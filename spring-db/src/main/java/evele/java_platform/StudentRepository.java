package evele.java_virtual;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
public interface StudentRepository extends JpaRepository<Student, Integer> {
    @Query(value = "SELECT SLEEP(0.1)", nativeQuery = true)
    void callDelayedProcedure();

}