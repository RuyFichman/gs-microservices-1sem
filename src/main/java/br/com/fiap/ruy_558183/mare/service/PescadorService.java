package br.com.fiap.ruy_558183.mare.service;

import br.com.fiap.ruy_558183.mare.dto.PescadorDTO;
import br.com.fiap.ruy_558183.mare.entity.Pescador;
import br.com.fiap.ruy_558183.mare.exception.BusinessException;
import br.com.fiap.ruy_558183.mare.exception.ResourceNotFoundException;
import br.com.fiap.ruy_558183.mare.repository.PescadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PescadorService {

    private final PescadorRepository pescadorRepository;

    // ===== CREATE =====
    public PescadorDTO criar(PescadorDTO dto) {
        if (pescadorRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Já existe um pescador cadastrado com este email");
        }
        Pescador pescador = toEntity(dto);
        pescador = pescadorRepository.save(pescador);
        return toDTO(pescador);
    }

    // ===== READ (todos) =====
    public List<PescadorDTO> listarTodos() {
        return pescadorRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ===== READ (por id) =====
    public PescadorDTO buscarPorId(Long id) {
        Pescador pescador = pescadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Pescador não encontrado com id: " + id));
        return toDTO(pescador);
    }

    // ===== UPDATE =====
    public PescadorDTO atualizar(Long id, PescadorDTO dto) {
        Pescador pescador = pescadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Pescador não encontrado com id: " + id));

        // Se o email mudou, verificar duplicidade
        if (!pescador.getEmail().equals(dto.getEmail())
                && pescadorRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Já existe outro pescador com este email");
        }

        pescador.setNome(dto.getNome());
        pescador.setEmail(dto.getEmail());
        pescador.setModalidade(dto.getModalidade());
        pescador.setAnosExperiencia(dto.getAnosExperiencia());
        pescador.setDataCadastro(dto.getDataCadastro());

        pescador = pescadorRepository.save(pescador);
        return toDTO(pescador);
    }

    // ===== DELETE =====
    public void deletar(Long id) {
        if (!pescadorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pescador não encontrado com id: " + id);
        }
        pescadorRepository.deleteById(id);
    }

    // ===== Conversões =====
    private PescadorDTO toDTO(Pescador p) {
        return new PescadorDTO(
                p.getId(),
                p.getNome(),
                p.getEmail(),
                p.getModalidade(),
                p.getAnosExperiencia(),
                p.getDataCadastro()
        );
    }

    private Pescador toEntity(PescadorDTO dto) {
        Pescador p = new Pescador();
        p.setId(dto.getId());
        p.setNome(dto.getNome());
        p.setEmail(dto.getEmail());
        p.setModalidade(dto.getModalidade());
        p.setAnosExperiencia(dto.getAnosExperiencia());
        p.setDataCadastro(dto.getDataCadastro());
        return p;
    }



}
