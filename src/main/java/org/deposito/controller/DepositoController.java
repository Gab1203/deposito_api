package org.deposito.controller;

import lombok.AllArgsConstructor;
import org.deposito.dto.CreateDepositoDTO;
import org.deposito.dto.ResponseDepositoDTO;
import org.deposito.dto.UpdateDepositoDTO;
import org.deposito.service.DepositoService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/depositos")
public class DepositoController {

    private final DepositoService depositoService;

    public URI location(ResponseDepositoDTO responseDepositoDTO,
                        UriComponentsBuilder uriBuider){
        return uriBuider.path("api/v1/depositos/{id}").
                buildAndExpand(responseDepositoDTO.id()).toUri();

    }

    @PostMapping
    public ResponseEntity<ResponseDepositoDTO>
    criarDeposito(@RequestBody CreateDepositoDTO
                          createDepositoDTO, UriComponentsBuilder uriBuilder){

        ResponseDepositoDTO responseDepositoDTO = depositoService.criarDeposito(createDepositoDTO);

        URI uri = location(responseDepositoDTO, uriBuilder);
        return ResponseEntity.created(uri).body(responseDepositoDTO);

    }

    @GetMapping
    public ResponseEntity<Page<ResponseDepositoDTO>> buscarTodosDepositos(@ParameterObject Pageable filtros){

        return ResponseEntity.ok(depositoService.buscarTodosDepositos(filtros));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ResponseDepositoDTO> buscarDeposito(@PathVariable Long id){

        return ResponseEntity.ok(depositoService.buscarDeposito(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDepositoDTO> atualizarDeposito(@PathVariable Long id,
                                                                 @RequestBody UpdateDepositoDTO updateDepositoDTO){

        return ResponseEntity.ok(depositoService.atualizarDeposito(id,updateDepositoDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarDeposito(@PathVariable Long id){
        depositoService.deletarDeposito(id);
        return ResponseEntity.noContent().build();
    }

}
