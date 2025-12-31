import jakarta.persistence.EntityManager;
import org.example.jpa.config.util;
import org.example.jpa.entities.Student;

public class app {
    public static void main(String[] args) {

        EntityManager entityManager = util.getEntityManagerFactory().createEntityManager();
        entityManager.getTransaction().begin();

        Student student = new Student("antony", "kuria", "antonykuria@gmail.com");
        entityManager.persist(student);
        entityManager.getTransaction().commit();
        entityManager.close();

        util.shutdown();
    }
}