import org.springframework.stereotype.Service;
import java.util.List;
import com.tienda.online.model.Role;
import com.tienda.online.repository.RoleRepository;

@Service
public class RoleService {

    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    public List<Rol> obtenerTodos() {
        return repository.findAll();
    }

    public Rol obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Rol guardar(Rol rol) {
        return repository.save(rol);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}