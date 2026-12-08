package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "servicos")
public class Servico {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "Informe o nome do serviço.")
	@Size(min = 3, max = 60, message = "O nome deve ter entre 3 e 60 caracteres.")
	@Column(length = 60)
	private String nome;

	@NotBlank(message = "Informe a descrição do serviço.")
	@Size(max = 200, message = "A descrição deve ter no máximo 200 caracteres.")
	@Column(length = 200)
	private String descricao;

	@NotNull(message = "Informe o preço.")
	@DecimalMin(value = "0.01", message = "O preço deve ser maior que zero.")
	@Digits(integer = 8, fraction = 2, message = "Preço inválido (até 8 dígitos e 2 casas decimais).")
	@Column(precision = 10, scale = 2)
	private BigDecimal preco;

	@NotNull(message = "Informe a duração em minutos.")
	@Min(value = 10, message = "A duração mínima é de 10 minutos.")
	@Max(value = 1440, message = "A duração máxima é de 1440 minutos (24 horas).")
	private Integer duracaoMinutos;

	public Servico() {
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public Integer getDuracaoMinutos() {
		return duracaoMinutos;
	}

	public void setDuracaoMinutos(Integer duracaoMinutos) {
		this.duracaoMinutos = duracaoMinutos;
	}
}
