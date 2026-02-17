package com.taniadiaz.apirest.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taniadiaz.apirest.apirest.Entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    

}
