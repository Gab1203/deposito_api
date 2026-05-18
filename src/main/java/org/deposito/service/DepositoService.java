package org.deposito.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.deposito.dto.CreateDepositoDTO;
import org.deposito.dto.ResponseDepositoDTO;
import org.deposito.dto.UpdateDepositoDTO;
import org.deposito.model.Deposito;
import org.deposito.repository.DepositoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class DepositoService {

    private final DepositoRepository depositos;

    private Deposito getDepositoById(Long id){
        return depositos.findById(id).orElseThrow( () ->
            new EntityNotFoundException("Depósito não encontrado!")
        );
    }

    @Transactional
    public ResponseDepositoDTO criarDeposito(CreateDepositoDTO createDepositoDTO){

        Deposito deposito = depositos.save(Deposito.builder().
                valor(createDepositoDTO.valor()).
                data(createDepositoDTO.data()).
                descricao(createDepositoDTO.descricao()).
                categoria(createDepositoDTO.categoria()).
                build());

        return ResponseDepositoDTO.builder().
                descricao(deposito.getDescricao()).data(deposito.getData()).
                valor(deposito.getValor()).id(deposito.getId()).
                categoria(deposito.getCategoria())
                .build();
    }

    public Page<ResponseDepositoDTO> buscarTodosDepositos(Pageable filtros){

        return depositos.findAll(filtros).map(deposito -> ResponseDepositoDTO.builder().
                descricao(deposito.getDescricao()).data(deposito.getData()).
                valor(deposito.getValor()).id(deposito.getId()).
                categoria(deposito.getCategoria())
                .build());
    }

    public ResponseDepositoDTO buscarDeposito(Long id){

        Deposito deposito = getDepositoById(id);
        return ResponseDepositoDTO.builder().
                descricao(deposito.getDescricao()).data(deposito.getData()).
                valor(deposito.getValor()).id(deposito.getId()).
                categoria(deposito.getCategoria())
                .build();
    }

    @Transactional
    public ResponseDepositoDTO atualizarDeposito(Long id, UpdateDepositoDTO updateDepositoDTO){
        Deposito deposito = getDepositoById(id);

        deposito.setData(updateDepositoDTO.data());
        deposito.setCategoria(updateDepositoDTO.categoria());
        deposito.setDescricao(updateDepositoDTO.descricao());
        deposito.setValor(updateDepositoDTO.valor());

        return ResponseDepositoDTO.builder().
                descricao(deposito.getDescricao()).data(deposito.getData()).
                valor(deposito.getValor()).id(deposito.getId()).
                categoria(deposito.getCategoria())
                .build();
    }

    @Transactional
    public void deletarDeposito(Long id){

        Deposito deposito = getDepositoById(id);
        depositos.delete(deposito);
    }
}
