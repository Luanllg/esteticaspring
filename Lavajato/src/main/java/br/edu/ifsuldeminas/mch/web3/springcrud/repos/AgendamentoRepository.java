package br.edu.ifsuldeminas.mch.web3.springcrud.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Agendamento;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Integer> {

	boolean existsByServicoId(Integer servicoId);
}
