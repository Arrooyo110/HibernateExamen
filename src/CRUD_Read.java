import model.PedidoLinea;
import org.hibernate.*;

import java.util.List;

public class CRUD_Read {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        //Buscar
        PedidoLinea pedidoLinea = session.get(PedidoLinea.class, 1L);
        if (pedidoLinea != null) {
            System.out.println("pedidoLinea encontrado " + pedidoLinea);
        } else {
            System.out.println("pedidoLinea no encontrado");
        }

        //Buscar todos
        List<PedidoLinea> pedidosLinea = session.createQuery("from PedidoLinea", PedidoLinea.class).list();

        for (PedidoLinea a : pedidosLinea) {
            System.out.println(a);
        }
    }


}


