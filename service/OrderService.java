import org.springframework.stereotype.Service;
import java.util.List;
import com.tienda.online.model.Order;
import com.tienda.online.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Orden> obtenerTodos() {
        return repository.findAll();
    }

    public Orden obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Orden guardar(Orden orden) {
        return repository.save(orden);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}