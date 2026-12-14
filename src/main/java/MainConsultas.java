import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import model.Departamento;
import model.Empleado;
import java.util.List;

public class MainConsultas {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("miUnidadPersistencia");
        EntityManager em = entityManagerFactory.createEntityManager();
        inicializar(em);

        System.out.println("---- Named Queries ----");
        TypedQuery<Empleado> query = em.createQuery("Empleado.buscarPorRangoSalarial", Empleado.class);
        query.setParameter("min",1000);
        query.setParameter("max",2000);

        List<Empleado> empleadoArrayList = query.getResultList();
        empleadoArrayList.forEach(System.out::println);
        //---------------------------------------------------------------------------------\\
        em.close();
        entityManagerFactory.close();
    }

    private static void inicializar(EntityManager em) {
        Departamento d = new Departamento("Logistica");
        em.getTransaction().begin();
        d.addEmpleado(new Empleado("Empleado1", 1500.0));
        d.addEmpleado(new Empleado("Empleado1", 1000.0));
        em.persist(d);
        em.getTransaction().commit();
        em.close();
    }
}
