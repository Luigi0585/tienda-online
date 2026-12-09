import org.springframework.stereotype.Service;
import java.util.List;
import com.tienda.online.model.Categoria;
import com.tienda.online.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> obtenerTodos() {
        return repository.findAll();
    }

    public Categoria obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Categoria guardar(Categoria categoria) {
        return repository.save(categoria);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}