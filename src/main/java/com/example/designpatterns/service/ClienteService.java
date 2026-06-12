package com.example.designpatterns.service;

import com.example.designpatterns.model.Cliente;
import com.example.designpatterns.model.ClienteRequest;

import java.util.List;

public interface ClienteService {

    List<Cliente> listarTodos();

    Cliente buscarPorId(Long id);

    Cliente salvar(ClienteRequest request);

    Cliente atualizar(Long id, ClienteRequest request);

    void deletar(Long id);
}
