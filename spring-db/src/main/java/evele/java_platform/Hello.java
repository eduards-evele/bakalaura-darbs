package evele.java_virtual;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
@RestController
@RequestMapping("/students")
public class Hello {

    @Autowired
    private StudentRepository studentRepository;


    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        //System.out.println(Thread.currentThread() + " " + id);
        return studentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException(Thread.currentThread().getName() + " " + id));
    }
    
    @GetMapping("/delay")
    public String delayed() {
        studentRepository.callDelayedProcedure();
        return "200";
    }
}