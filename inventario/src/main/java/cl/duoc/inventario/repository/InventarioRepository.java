package cl.duoc.inventario.repository;

import cl.duoc.inventario.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventarioRepository extends JpaRepository<cl.duoc.inventario.model.Inventario, Long>     {


}
