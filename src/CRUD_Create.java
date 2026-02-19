import model.Pedido;
import model.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CRUD_Create {
    public static void main(String[] args) {

        // Obtener Session
        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = null;

        try {
            // Iniciar transacción
            tx = session.beginTransaction();

            // 1. Crear y guardar un Pedido primero (o buscar uno existente con session.get(Pedido.class, id))
            Pedido pedido = new Pedido();
            pedido.setClienteEmail("cliente@ejemplo.com");
            pedido.setFecha(LocalDate.now());
            pedido.setEstado("PENDIENTE");
            session.persist(pedido); // Es necesario guardar el pedido antes si es nuevo

            // 2. Crear la línea de pedido
            PedidoLinea pedidoLinea = new PedidoLinea("Porsche cayenne", 5, BigDecimal.valueOf(32999.00));

            // 3. ¡IMPORTANTE! Asignar el pedido a la línea de pedido
            pedidoLinea.setPedido(pedido);

            // 4. Guardar pedidolinea
            session.persist(pedidoLinea);

            // Confirmar cambios
            tx.commit();

            System.out.println("PedidoLinea guardado con éxito: " + pedidoLinea.getProducto());

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        HibernateUtil.shutdown();
    }
}