package com.techlab.api_techlab.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.techlab.api_techlab.dto.ProductoConCategoria;
import com.techlab.api_techlab.exception.ProductoDuplicadoExc;
import com.techlab.api_techlab.exception.ProductoNoEncontradoExc;
import com.techlab.api_techlab.model.Categoria;
import com.techlab.api_techlab.model.Producto;
import com.techlab.api_techlab.repository.CategoriaRepository;
import com.techlab.api_techlab.repository.ProductoRepository;
import com.techlab.api_techlab.util.Validador;



@Service
public class ProductoService {

    private final ProductoRepository repository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository repository, CategoriaRepository categoriaRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
    }

    // GET de productos: devuelve todos los productos de la base de datos
    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    // GET de productos/{id}: devuelve un producto por id (o lanza excepción si no existe)
    public Producto buscarPorId(int id) {
        Optional<Producto> resultado = repository.findById(id);
        if (resultado.isEmpty()) {
            throw new ProductoNoEncontradoExc("No se encontro un producto con el id " + id);
        }
        return resultado.get();
    }

    // POST de productos: valida y guarda un producto en la base de datos
    public Producto guardar(Producto p) {
        Validador.validarNombre(p.getName());
        Validador.validarPrecio(p.getPrecio());
        Validador.validarStock(p.getStock());

        // Regla de negocio: no puede haber dos productos con el mismo nombre (409)
        if (repository.existsByNombreIgnoreCase(p.getName())) {
            throw new ProductoDuplicadoExc("Ya existe un producto con el nombre " + p.getName());
        }
        p.setId(0);
        p.setCategoria(obtenerCategoria(p));
        return repository.save(p);
    }

    // PUT /productos/{id}
    public Producto actualizar(int id, Producto datos) {
        // Si el id no existe, obtenerPorId lanza la excepción y no se modifica nada
        Producto p = buscarPorId(id);

        Validador.validarNombre(datos.getName());
        Validador.validarPrecio(datos.getPrecio());
        Validador.validarStock(datos.getStock());

        // El nombre puede repetirse solo si es el del mismo producto
        if (repository.existsByNombreIgnoreCaseAndIdNot(datos.getName(), id)) {
            throw new ProductoDuplicadoExc("Ya existe un producto con el nombre " + datos.getName());
        }

        p.setName(datos.getName());
        p.setPrecio(datos.getPrecio());
        p.setStock(datos.getStock());
        p.setCategoria(obtenerCategoria(datos));

        // Como p ya tiene un id existente, save() hace un UPDATE
        return repository.save(p);
    }

    // DELETE /productos/{id}
    public void eliminar(int id) {
        // Primero se busca, así un id inexistente responde 404
        Producto p = buscarPorId(id);
        repository.delete(p);
    }

    // GET /productos/categoria/{categoria}
    // Versión temporal: recorre los productos de la base.
    // En el paso 16 se reemplaza por una consulta que filtra en la base.
    public List<Producto> listarPorCategoria(String categoria) {
        return repository.findByCategoriaNombre(categoria);
    }

    // Comprueba que la categoría enviada exista en la base y la devuelve completa
    private Categoria obtenerCategoria(Producto p) {
        if (p.getCategoria() == null) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }
        int idCategoria = p.getCategoria().getId();
        Optional<Categoria> resultado = categoriaRepository.findById(idCategoria);
        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("No existe la categoría con id " + idCategoria);
        }
        return resultado.get();
    }

    // Clase 14 //

    // GET /productos?nombre=cafe
    public List<Producto> buscarPorNombre(String texto) {
        return repository.findByNombreContainingIgnoreCase(texto);
    }

    // GET /productos/valor-inventario
    public BigDecimal calcularValorInventario() {
        BigDecimal valor = repository.calcularValorInventario();
        if (valor == null) {
            return BigDecimal.ZERO;
        }
        return valor;
    }

    // GET /productos/con-categoria
    public List<ProductoConCategoria> listarConCategoria() {
        return repository.listarConCategoria();
    }

    // Lo usa PedidoService: resta las unidades vendidas y guarda el producto.
    // El stock ya se validó antes, por eso aquí no se vuelve a comprobar.
    public void descontarStock(Producto p, int cantidad) {
        p.setStock(p.getStock() - cantidad);
        repository.save(p);
    }
}