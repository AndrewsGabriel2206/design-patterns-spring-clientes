package com.example.designpatterns.service;

import com.example.designpatterns.model.Cliente;
import com.example.designpatterns.model.ClienteRequest;
import com.example.designpatterns.model.Endereco;
import com.example.designpatterns.repository.ClienteRepository;
import com.example.designpatterns.repository.EnderecoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;
    private final EnderecoService enderecoService;

    public ClienteServiceImpl(ClienteRepository clienteRepository,
                              EnderecoRepository enderecoRepository,
                              EnderecoService enderecoService) {
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
        this.enderecoService = enderecoService;
    }

    @Override
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    @Override
    public Cliente salvar(ClienteRequest request) {
        Endereco endereco = buscarOuCriarEndereco(request.getCep());

        Cliente cliente = new Cliente();
        cliente.setNome(request.getNome());
        cliente.setEmail(request.getEmail());
        cliente.setEndereco(endereco);

        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente atualizar(Long id, ClienteRequest request) {
        Cliente cliente = buscarPorId(id);
        Endereco endereco = buscarOuCriarEndereco(request.getCep());

        cliente.setNome(request.getNome());
        cliente.setEmail(request.getEmail());
        cliente.setEndereco(endereco);

        return clienteRepository.save(cliente);
    }

    @Override
    public void deletar(Long id) {
        Cliente cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
    }

    private Endereco buscarOuCriarEndereco(String cep) {
        return enderecoRepository.findByCep(cep)
                .orElseGet(() -> enderecoRepository.save(enderecoService.buscarEnderecoPorCep(cep)));
    }
}
