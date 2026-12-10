package dto;

import java.text.SimpleDateFormat;

import models.Reserva;

public class ReservaDto {

	public Long id;
	public String cliente;
	public String produto;
	public int quantidade;
	public String observacao;
	public String data;
	public String status;
	public double valor;

	public ReservaDto() {

	}

	public ReservaDto(Reserva r) {
		this.id = r.id;
		this.cliente = r.nomeCliente;
		this.produto = r.produto != null ? r.produto.nomeProduto : "";
		this.quantidade = r.quantidade;
		this.observacao = r.observacao != null ? r.observacao : "";
		this.data = r.data != null ? new SimpleDateFormat("dd/MM/yyyy").format(r.data) : "";
		this.status = r.status.name();
		this.valor = r.getValorTotal();
	}
}
