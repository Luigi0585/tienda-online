import org.springframework.stereotype.Service;
import java.util.List;
import com.tienda.online.model.Tag;
import com.tienda.online.repository.TagRepository;

@Service
public class TagService {

    private final TagRepository repository;

    public TagService(TagRepository repository) {
        this.repository = repository;
    }

    public List<Etiqueta> obtenerTodos() {
        return repository.findAll();
    }

    public Etiqueta obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Etiqueta guardar(Etiqueta etiqueta) {
        return repository.save(etiqueta);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}