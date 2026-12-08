package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "agendamentos")
public class Agendamento {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "Informe o nome do cliente.")
	@Size(min = 3, max = 80, message = "O nome deve ter entre 3 e 80 caracteres.")
	@Column(length = 80)
	private String nomeCliente;

	@NotBlank(message = "Informe o modelo do veículo.")
	@Size(min = 2, max = 50, message = "O modelo deve ter entre 2 e 50 caracteres.")
	@Column(length = 50)
	private String modelo;

	@NotBlank(message = "Informe a placa do veículo.")
	@Pattern(regexp = "^[A-Za-z]{3}[0-9][A-Za-z0-9][0-9]{2}$",
	         message = "Placa inválida. Use o formato ABC1234 ou ABC1D23.")
	@Column(length = 7)
	private String placa;

	@NotNull(message = "Informe a data e a hora do agendamento.")
	@Future(message = "A data e a hora do agendamento devem estar no futuro.")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	private LocalDateTime dataHora;

	@NotNull(message = "Selecione um serviço.")
	@ManyToOne(optional = false)
	@JoinColumn(name = "servico_id")
	private Servico servico;

	public Agendamento() {
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = (placa == null) ? null : placa.trim().toUpperCase();
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	public Servico getServico() {
		return servico;
	}

	public void setServico(Servico servico) {
		this.servico = servico;
	}
}
