import org.springframework.stereotype.Service;
import java.util.List;
import com.tienda.online.model.Marca;
import com.tienda.online.repository.BrandRepository;

@Service
public class BrandService {

    private final BrandRepository repository;

    public BrandService(BrandRepository repository) {
        this.repository = repository;
    }

    public List<Marca> obtenerTodos() {
        return repository.findAll();
    }

    public Marca obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Marca guardar(Marca marca) {
        return repository.save(marca);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}