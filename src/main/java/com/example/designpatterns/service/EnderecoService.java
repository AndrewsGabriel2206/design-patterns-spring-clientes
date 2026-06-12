package com.example.designpatterns.service;

import com.example.designpatterns.model.Endereco;
import org.springframework.stereotype.Service;

@Service
public class EnderecoService {

    public Endereco buscarEnderecoPorCep(String cep) {
        Endereco endereco = new Endereco();
        endereco.setCep(cep);
        endereco.setLogradouro("Rua Exemplo");
        endereco.setBairro("Centro");
        endereco.setCidade("Bauru");
        endereco.setEstado("SP");
        return endereco;
    }
}
