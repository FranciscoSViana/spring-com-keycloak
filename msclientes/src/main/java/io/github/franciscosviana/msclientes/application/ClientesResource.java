package io.github.franciscosviana.msclientes.application;

import io.github.franciscosviana.msclientes.application.representation.ClienteSaveRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/clientes")
public class ClientesResource {

    private final ClienteService clienteService;

    @GetMapping
    public String status() {
        return "ok";
    }

    @GetMapping(params = "cpf")
    public ResponseEntity dadosClientes(@RequestParam("cpf") String cpf) {
        var cliente = clienteService.getByCpf(cpf);

        if (cliente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cliente);
    }

    @PostMapping
    public ResponseEntity save(@RequestBody ClienteSaveRequest clienteSaveRequest) {
        var cliente = clienteSaveRequest.toModel();

        clienteService.save(cliente);

        URI headerLocation = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .query("cpf={cpf}")
                .buildAndExpand(cliente.getCpf())
                .toUri();

        return ResponseEntity.created(headerLocation).build();
    }
}
