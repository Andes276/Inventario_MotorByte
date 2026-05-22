package cl.duoc.inventario.service.impl;

import org.springframework.stereotype.Service;

import cl.duoc.inventario.dto.InventarioResponseDto;
import cl.duoc.inventario.model.Inventario;
import cl.duoc.inventario.repository.InventarioRepository;
import java.util.List;
import cl.duoc.inventario.service.InventarioService;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class InventarioServiceImpl implements InventarioService {

    private final InventarioRepository repository;
    
    InventarioResponseDto toDto(Inventario entity) {
        return new InventarioResponseDto(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getStock(),
            entity.getPrice()
        );
    }   

    Inventario toEntity(InventarioResponseDto dto) {
        return new Inventario(
            dto.getId(),
            dto.getName(),
            dto.getDescription(),
            dto.getStock(),
            dto.getPrice()
        );
    }

    @Override
    public List<InventarioResponseDto> findAll() {
        return repository.findAll().stream().map(this::toDo).toList();
    }

    @Override
    public InventarioResponseDto findById(Long id) {
        return repository.findById(id).map(this::toDo).orElseThrow();
    }
}
