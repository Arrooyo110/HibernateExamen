import model.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class CRUD_Delete {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            // Recuperar alumno
            PedidoLinea pedidoLinea = session.get(PedidoLinea.class, 1L);

            if (pedidoLinea != null) {
                // Eliminar alumno
                session.remove(pedidoLinea);
                tx.commit();

                System.out.println("pedidoLinea eliminado");
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
