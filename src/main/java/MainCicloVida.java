import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Empleado;

public class MainCicloVida {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("miUnidadPersistencia");
        EntityManager em = entityManagerFactory.createEntityManager();

        em.getTransaction().begin();
            Empleado e = new Empleado("Empleado", 1100.0);
            em.persist(e);

        em.getTransaction().commit();


        em.close();
        entityManagerFactory.close();
    }
}
