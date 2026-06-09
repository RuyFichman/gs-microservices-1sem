package br.com.fiap.ruy_558183.mare.service;

import br.com.fiap.ruy_558183.mare.dto.RegistroPescaDTO;
import br.com.fiap.ruy_558183.mare.entity.Pescador;
import br.com.fiap.ruy_558183.mare.entity.RegistroPesca;
import br.com.fiap.ruy_558183.mare.exception.ResourceNotFoundException;
import br.com.fiap.ruy_558183.mare.repository.PescadorRepository;
import br.com.fiap.ruy_558183.mare.repository.RegistroPescaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegistroPescaService {


    private final RegistroPescaRepository registroRepository;
    private final PescadorRepository pescadorRepository;


    // ===== CREATE =====
    public RegistroPescaDTO criar(RegistroPescaDTO dto) {
        Pescador pescador = buscarPescador(dto.getPescadorId());
        RegistroPesca registro = toEntity(dto, pescador);
        registro = registroRepository.save(registro);
        return toDTO(registro);
    }

    // ===== READ (todos) =====
    public List<RegistroPescaDTO> listarTodos() {
        return registroRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ===== READ (por id) =====
    public RegistroPescaDTO buscarPorId(Long id) {
        RegistroPesca registro = registroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Registro de pesca não encontrado com id: " + id));
        return toDTO(registro);
    }

    // ===== UPDATE =====
    public RegistroPescaDTO atualizar(Long id, RegistroPescaDTO dto) {
        RegistroPesca registro = registroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Registro de pesca não encontrado com id: " + id));

        Pescador pescador = buscarPescador(dto.getPescadorId());

        registro.setEspecieCapturada(dto.getEspecieCapturada());
        registro.setLocalPesca(dto.getLocalPesca());
        registro.setPesoTotalKg(dto.getPesoTotalKg());
        registro.setDataPesca(dto.getDataPesca());
        registro.setCondicoesMar(dto.getCondicoesMar());
        registro.setPescador(pescador);

        registro = registroRepository.save(registro);
        return toDTO(registro);
    }

    // ===== DELETE =====
    public void deletar(Long id) {
        if (!registroRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Registro de pesca não encontrado com id: " + id);
        }
        registroRepository.deleteById(id);
    }

    // ===== Helpers =====
    private Pescador buscarPescador(Long pescadorId) {
        return pescadorRepository.findById(pescadorId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Pescador não encontrado com id: " + pescadorId));
    }

    private RegistroPescaDTO toDTO(RegistroPesca registroPesca) {
        return new RegistroPescaDTO(
                registroPesca.getId(),
                registroPesca.getEspecieCapturada(),
                registroPesca.getLocalPesca(),
                registroPesca.getPesoTotalKg(),
                registroPesca.getDataPesca(),
                registroPesca.getCondicoesMar(),
                registroPesca.getPescador().getId()
        );
    }

    private RegistroPesca toEntity(RegistroPescaDTO dto, Pescador pescador) {
        RegistroPesca registroPesca = new RegistroPesca();
        registroPesca.setId(dto.getId());
        registroPesca.setEspecieCapturada(dto.getEspecieCapturada());
        registroPesca.setLocalPesca(dto.getLocalPesca());
        registroPesca.setPesoTotalKg(dto.getPesoTotalKg());
        registroPesca.setDataPesca(dto.getDataPesca());
        registroPesca.setCondicoesMar(dto.getCondicoesMar());
        registroPesca.setPescador(pescador);
        return registroPesca;
    }


}
