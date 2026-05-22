package cl.duoc.inventario.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.inventario.dto.InventarioResponseDto;
import cl.duoc.inventario.service.InventarioService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/inventario")


public class InventarioController {

    private final InventarioService Service;

    public InventarioController(InventarioService service) {
        this.Service = service;
    }

    @GetMapping
    public List<InventarioResponseDto> findAll() {
        return Service.findAll();
    }

    @GetMapping("/{id}")
    public InventarioResponseDto findById(@RequestParam Long id) {
        return Service.findById(id);
    }
    

}
