package vic.infraestructura;

import vic.dominio.Medicina;
import java.util.List;

public interface MedicinaRepositorio {
    List<Medicina> getAll();
}
