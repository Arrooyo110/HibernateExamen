import model.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;

public class CRUD_Update {
    public static void main(String[] args) {
        Transaction tx = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            tx = session.beginTransaction();

            PedidoLinea pedidoLinea = session.get(PedidoLinea.class,2L);

            if(pedidoLinea!=null){
                pedidoLinea.setPrecioUnitario(BigDecimal.valueOf(676767.00));
                tx.commit();
                System.out.println("Cambio realizado");
            }
        } catch (Exception e) {
            e.printStackTrace();
            if(tx!=null) tx.rollback();
        }
    }
}
