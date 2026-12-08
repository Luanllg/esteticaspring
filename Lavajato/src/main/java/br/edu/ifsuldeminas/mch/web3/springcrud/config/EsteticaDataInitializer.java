package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Agendamento;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Servico;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AgendamentoRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.ServicoRepository;
import jakarta.transaction.Transactional;

@Component
@Transactional
public class EsteticaDataInitializer implements CommandLineRunner {

	@Autowired
	private ServicoRepository servicoRepository;

	@Autowired
	private AgendamentoRepository agendamentoRepository;

	@Override
	public void run(String... args) throws Exception {
		Servico lavagem = criarServico("Lavagem Detalhada",
				"Lavagem externa completa, rodas, caixas de roda e secagem manual.",
				"120.00", 90);
		Servico polimento = criarServico("Polimento Técnico",
				"Correção de riscos leves e marcas de lavagem com acabamento em cera.",
				"450.00", 300);
		Servico vitrificacao = criarServico("Vitrificação Cerâmica",
				"Proteção cerâmica da pintura com garantia de longa duração.",
				"1800.00", 1200);
		Servico higienizacao = criarServico("Higienização Interna",
				"Limpeza profunda de bancos, carpetes, painel e teto.",
				"280.00", 180);

		servicoRepository.save(lavagem);
		servicoRepository.save(polimento);
		servicoRepository.save(vitrificacao);
		servicoRepository.save(higienizacao);

		agendamentoRepository.save(criarAgendamento("Carlos Eduardo", "Honda Civic", "ABC1D23", 1, 9, polimento));
		agendamentoRepository.save(criarAgendamento("Mariana Souza", "Jeep Compass", "QWE4567", 2, 14, lavagem));
	}

	private Servico criarServico(String nome, String descricao, String preco, int minutos) {
		Servico servico = new Servico();
		servico.setNome(nome);
		servico.setDescricao(descricao);
		servico.setPreco(new BigDecimal(preco));
		servico.setDuracaoMinutos(minutos);
		return servico;
	}

	private Agendamento criarAgendamento(String cliente, String modelo, String placa,
	                                     int diasAFrente, int hora, Servico servico) {
		Agendamento agendamento = new Agendamento();
		agendamento.setNomeCliente(cliente);
		agendamento.setModelo(modelo);
		agendamento.setPlaca(placa);
		agendamento.setDataHora(LocalDateTime.now().plusDays(diasAFrente)
				.withHour(hora).withMinute(0).withSecond(0).withNano(0));
		agendamento.setServico(servico);
		return agendamento;
	}
}
