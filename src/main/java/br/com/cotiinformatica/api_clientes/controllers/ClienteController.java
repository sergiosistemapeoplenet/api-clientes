package br.com.cotiinformatica.api_clientes.controllers;

import br.com.cotiinformatica.api_clientes.dtos.ClienteRequest;
import br.com.cotiinformatica.api_clientes.dtos.ClienteResponse;
import br.com.cotiinformatica.api_clientes.entities.Cliente;
import br.com.cotiinformatica.api_clientes.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @PostMapping
    public ResponseEntity<?> post(@RequestBody ClienteRequest request){

        var cliente = new Cliente();

        cliente.setNome(request.nome());
        cliente.setEmail(request.email());
        cliente.setCpf(request.cpf());
        cliente.setPlanoId(request.planoId());

        try {
            var id = clienteRepository.inserir(cliente);

            var response = new ClienteResponse(
                 id, cliente.getNome(), cliente.getEmail(), cliente.getCpf(), cliente.getPlanoId()
            );

            var result =  Map.of(
                    "mensagem", "Cliente cadastrado com sucesso.",
                    "cliente", response,
                    "dataHoraCadastro", LocalDateTime.now()
            );

            //HTTP CREATED (201)
            return ResponseEntity.status(201).body(result);
        }
        catch(Exception e) {
            //HTTP 500 (INTERNAL SERVER ERROR)
            return ResponseEntity.status(500).body("Falha: " + e.getMessage());
        }
    }

    @PutMapping("{id}")
    public ResponseEntity<?> put(@PathVariable Integer id, @RequestBody ClienteRequest request){

        var cliente = new Cliente();

        cliente.setId(id);
        cliente.setNome(request.nome());
        cliente.setEmail(request.email());
        cliente.setCpf(request.cpf());
        cliente.setPlanoId(request.planoId());

        try {
           if(clienteRepository.alterar(cliente)) {
               var response = new ClienteResponse(
                       id, cliente.getNome(), cliente.getEmail(), cliente.getCpf(), cliente.getPlanoId()
               );

               var result =  Map.of(
                       "mensagem", "Cliente atualizado com sucesso.",
                       "cliente", response,
                       "dataHoraAlteracao", LocalDateTime.now()
               );

               //HTTP OK (200)
               return ResponseEntity.status(200).body(result);
           }
           else {
               //HTTP 404 (NOT FOUND)
               return ResponseEntity.status(404).body("Cliente não encontrado para edição. Verifique o id informado.");
           }
        }
        catch(Exception e) {
            //HTTP 500 (INTERNAL SERVER ERROR)
            return ResponseEntity.status(500).body("Falha: " + e.getMessage());
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){

        try {
            if(clienteRepository.inativar(id)) {

                var result =  Map.of(
                        "mensagem", "Cliente excluido com sucesso.",
                        "id", id,
                        "dataHoraExclusao", LocalDateTime.now()
                );

                //HTTP OK (200)
                return ResponseEntity.status(200).body(result);
            }
            else {
                //HTTP 404 (NOT FOUND)
                return ResponseEntity.status(404).body("Cliente não encontrado para exclusão. Verifique o id informado.");
            }
        }
        catch(Exception e) {
            //HTTP 500 (INTERNAL SERVER ERROR)
            return ResponseEntity.status(500).body("Falha: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> get(@RequestParam String nome) {

        try {

            //Consultando os clientes no banco e retornando uma lista
            var clientes = clienteRepository.obterPorNome(nome);

            //Copiando a lista de clientes para uma lista do DTO
            var response = clientes.stream()
                    .map(cliente -> new ClienteResponse(
                            cliente.getId(),
                            cliente.getNome(),
                            cliente.getEmail(),
                            cliente.getCpf(),
                            cliente.getPlanoId()
                    )).toList();

            //HTTP 200 (OK)
            return ResponseEntity.status(200).body(response);
        }
        catch(Exception e) {
            //HTTP 500 (INTERNAL SERVER ERROR)
            return ResponseEntity.status(500).body("Falha: " + e.getMessage());
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {

        try {
            //Consultando o cliente através do ID
            var cliente = clienteRepository.obterPorId(id);

            if(cliente != null) {
                var response = new ClienteResponse(
                  cliente.getId(), cliente.getNome(), cliente.getEmail(), cliente.getCpf(), cliente.getPlanoId()
                );

                //HTTP 200 (OK)
                return ResponseEntity.status(200).body(response);
            }
            else {
                //HTTP 404 (NOT FOUNF)
                return ResponseEntity.status(404).body("Cliente não encontrado. Verifique o id informado.");
            }
        }
        catch(Exception e) {
            //HTTP 500 (INTERNAL SERVER ERROR)
            return ResponseEntity.status(500).body("Falha: " + e.getMessage());
        }
    }
}
