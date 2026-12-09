import org.springframework.stereotype.Service;
import java.util.List;
import com.tienda.online.model.OrdenarItem;
import com.tienda.online.repository.OrderItemRepository;

@Service
public class OrderItemService {

    private final OrderItemRepository repository;

    public OrderService(OrderItemRepository repository) {
        this.repository = repository;
    }

    public List<OrdenarItem> obtenerTodos() {
        return repository.findAll();
    }

    public OrdenarItem obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public OrdenarItem guardar(OrdenarItem ordenarItem) {
        return repository.save(ordenarItem);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}