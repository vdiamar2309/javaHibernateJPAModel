import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Departamento;
import model.Empleado;

public class main {
    public static void main(String[] args) {
        EntityManagerFactory manager = Persistence.createEntityManagerFactory("miUnidadPersistencia");
        EntityManager em = manager.createEntityManager();

        em.getTransaction().begin();

        System.out.println("--------------------------");

        Departamento d = new Departamento("Departamento 1");
        for (int i = 1; i < 31; i++) {
            d.addEmpleado(new Empleado("empleado" + i, 30.0));
        }

        em.persist(d);
        em.getTransaction().commit();
        em.close();
        manager.close();
        System.out.println("main.main");

    }
}
