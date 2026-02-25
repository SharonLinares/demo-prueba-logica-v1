package com.sharito.demo.demo_prueba_logica_v1.dto;

public class VentaDto {

	private TipoProducto tipoProducto;
	private String tipoCliente;
	private String nombreProduto;
	private double valorVenta;



	public VentaDto(TipoProducto tipoProducto, String tipoCliente, String nombreProduto, double valorVenta) {
		super();
		this.tipoProducto = tipoProducto;
		this.tipoCliente = tipoCliente;
		this.nombreProduto = nombreProduto;
		this.valorVenta = valorVenta;
	}

	public TipoProducto getTipoProducto() {
		return tipoProducto;
	}

	public void setTipoProducto(TipoProducto tipoProducto) {
		this.tipoProducto = tipoProducto;
	}

	public String getTipoCliente() {
		return tipoCliente;
	}

	public void setTipoCliente(String tipoCliente) {
		this.tipoCliente = tipoCliente;
	}

	public String getNombreProduto() {
		return nombreProduto;
	}

	public void setNombreProduto(String nombreProduto) {
		this.nombreProduto = nombreProduto;
	}

	public double getValorVenta() {
		return valorVenta;
	}

	public void setValorVenta(double valorVenta) {
		this.valorVenta = valorVenta;
	}

}
