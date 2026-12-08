package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Agendamento;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AgendamentoRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.ServicoRepository;
import jakarta.validation.Valid;

@Controller
public class AgendamentoController {

	@Autowired
	private AgendamentoRepository agendamentoRepo;

	@Autowired
	private ServicoRepository servicoRepo;

	@GetMapping("/agendamentos")
	public String listAgendamentos(Model model) {
		List<Agendamento> agendamentos = agendamentoRepo.findAll(Sort.by("dataHora"));
		model.addAttribute("agendamentosList", agendamentos);
		return "agendamentos";
	}

	@GetMapping("/agendamentos/form")
	public String agendamentoForm(@ModelAttribute("agendamento") Agendamento agendamento,
	                              Model model) {
		model.addAttribute("servicos", servicoRepo.findAll());
		return "agendamento_form";
	}

	@PostMapping("/agendamentos/save")
	public String agendamentoSave(@Valid @ModelAttribute("agendamento") Agendamento agendamento,
	                              BindingResult result,
	                              Model model) {

		if (result.hasErrors()) {
			model.addAttribute("servicos", servicoRepo.findAll());
			return "agendamento_form";
		}

		agendamentoRepo.save(agendamento);

		return "redirect:/agendamentos";
	}

	@GetMapping("/agendamentos/update/{id}")
	public String agendamentoUpdate(@PathVariable("id") Integer id, Model model) {

		Agendamento agendamento = agendamentoRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Id de agendamento inválido."));

		model.addAttribute("agendamento", agendamento);
		model.addAttribute("servicos", servicoRepo.findAll());
		return "agendamento_form";
	}

	@GetMapping("/agendamentos/delete/{id}")
	public String agendamentoDelete(@PathVariable("id") Integer id) {

		Agendamento agendamento = agendamentoRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Id de agendamento inválido."));

		agendamentoRepo.delete(agendamento);
		return "redirect:/agendamentos";
	}
}
