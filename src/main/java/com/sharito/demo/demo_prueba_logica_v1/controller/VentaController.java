package com.sharito.demo.demo_prueba_logica_v1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharito.demo.demo_prueba_logica_v1.dto.VentaDto;
import com.sharito.demo.demo_prueba_logica_v1.service.ProductoService;

@RestController
@RequestMapping("/venta")
public class VentaController {

	@Autowired
	private ProductoService productoService;

	@PostMapping
	public ResponseEntity<VentaDto> crearVenta(@RequestBody VentaDto ventaDto) {

		return ResponseEntity.status(HttpStatus.CREATED).body(productoService.crearVenta(ventaDto));

	}

}
