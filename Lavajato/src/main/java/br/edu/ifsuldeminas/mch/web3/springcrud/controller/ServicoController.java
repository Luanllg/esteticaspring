package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Servico;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AgendamentoRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.ServicoRepository;
import jakarta.validation.Valid;

@Controller
public class ServicoController {

	@Autowired
	private ServicoRepository servicoRepo;

	@Autowired
	private AgendamentoRepository agendamentoRepo;

	@GetMapping("/servicos")
	public String listServicos(Model model) {
		List<Servico> servicos = servicoRepo.findAll();
		model.addAttribute("servicosList", servicos);
		return "servicos";
	}

	@GetMapping("/servicos/form")
	public String servicoForm(@ModelAttribute("servico") Servico servico) {
		return "servico_form";
	}

	@PostMapping("/servicos/save")
	public String servicoSave(@Valid @ModelAttribute("servico") Servico servico,
	                          BindingResult result) {

		if (result.hasErrors()) {
			return "servico_form";
		}

		servicoRepo.save(servico);

		return "redirect:/servicos";
	}

	@GetMapping("/servicos/update/{id}")
	public String servicoUpdate(@PathVariable("id") Integer id, Model model) {

		Servico servico = servicoRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Id de serviço inválido."));

		model.addAttribute("servico", servico);
		return "servico_form";
	}

	@GetMapping("/servicos/delete/{id}")
	public String servicoDelete(@PathVariable("id") Integer id,
	                            RedirectAttributes redirectAttributes) {

		Servico servico = servicoRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Id de serviço inválido."));

		// Um serviço usado em agendamentos não pode ser excluído (chave estrangeira)
		if (agendamentoRepo.existsByServicoId(id)) {
			redirectAttributes.addFlashAttribute("erro",
					"O serviço \"" + servico.getNome() + "\" possui agendamentos e não pode ser excluído.");
			return "redirect:/servicos";
		}

		servicoRepo.delete(servico);
		return "redirect:/servicos";
	}
}
