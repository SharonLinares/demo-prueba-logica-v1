package com.sharito.demo.demo_prueba_logica_v1.service;

import org.springframework.stereotype.Service;


import com.sharito.demo.demo_prueba_logica_v1.dto.VentaDto;

@Service
public class ProductoService {

	public VentaDto crearVenta(VentaDto ventaDto) {

		double valorIva = 0;

		switch (ventaDto.getTipoCliente()) {
		case "basico":
			valorIva = ventaDto.getValorVenta() * 0.21;

			break;

		case "premiun":
			valorIva = ventaDto.getValorVenta() * 0.19;

			break;

		case "vip":
			valorIva = ventaDto.getValorVenta() * 0.15;

			break;

		case "platino":
			valorIva = ventaDto.getValorVenta() * 0.10;

			break;

		default:

			System.out.println("error");

		}
		double valorActual = ventaDto.getValorVenta();
		double total = valorActual + valorIva;
		ventaDto.setValorVenta(total);
		return ventaDto;

	}

}
