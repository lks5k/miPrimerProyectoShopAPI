package com.COHORTE11.primerProyecto.repository;

import com.COHORTE11.primerProyecto.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    //AQUI VAAAAAA CUALQIER MÉTODO EXTRA QUE YO NECESITE
    //PARA MANIPULAR LOS DATOS
    //miMetodoPropio();
}