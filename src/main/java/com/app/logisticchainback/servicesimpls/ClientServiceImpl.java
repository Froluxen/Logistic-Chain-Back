package com.app.logisticchainback.servicesimpls;

import com.app.logisticchainback.dtos.ClientDTO;
import com.app.logisticchainback.entities.Client;
import com.app.logisticchainback.exceptions.ResourceNotFoundException;
import com.app.logisticchainback.mapperdtos.ClientMapper;
import com.app.logisticchainback.repositories.ClientRepository;
import com.app.logisticchainback.services.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ClientServiceImpl implements ClientService {
    @Autowired
    private ClientRepository clientRepository;

    private Client findClientOrThrow(Long customerID) {
        return clientRepository.findById(customerID)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee with ID: " + customerID + " not found"));
    }

    @Override
    public ClientDTO createClient(ClientDTO clientDTO) {
        Client client = ClientMapper.mapClientDTOtoClient(clientDTO);
        Client savedClient = clientRepository.save(client);
        return ClientMapper.mapClienttoClientDTO(savedClient);
    }

    @Override
    public ClientDTO updateClient(Long clientID, ClientDTO clientDTO) {
        Client client = findClientOrThrow(clientID);
        client.setFirstName(clientDTO.getFirstName());
        client.setLastName(clientDTO.getLastName());
        client.setEmail(clientDTO.getEmail());
        client.setPhoneNumber(clientDTO.getPhoneNumber());
        client.setAddress(clientDTO.getAddress());
        Client updatedClient = clientRepository.save(client);
        return ClientMapper.mapClienttoClientDTO(updatedClient);
    }

    @Override
    public String deleteClient(Long clientID) {
        Client client = findClientOrThrow(clientID);
        clientRepository.delete(client);
        return "customer with id: " + clientID + " has been deleted";
    }

    @Override
    public ClientDTO getClient(Long clientID) {
        Client client = findClientOrThrow(clientID);
        return ClientMapper.mapClienttoClientDTO(client);
    }

    @Override
    public List<ClientDTO> getAllClients() {
        List<Client> clients = clientRepository.findAll();
        return clients.stream().map(
                (ClientMapper::mapClienttoClientDTO
                )).collect(Collectors.toList());
    }
}