package io.github.franciscosviana.msavaliadorcredito.domain;

import io.github.franciscosviana.msavaliadorcredito.domain.model.CartaoCliente;
import io.github.franciscosviana.msavaliadorcredito.domain.model.DadosCliente;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SituacaoCliente {

    private DadosCliente dadosCliente;
    private List<CartaoCliente> cartoes;
}
