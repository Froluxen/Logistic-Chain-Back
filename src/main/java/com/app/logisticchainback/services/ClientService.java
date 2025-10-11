package com.app.logisticchainback.services;

import com.app.logisticchainback.dtos.ClientDTO;

import java.util.List;

public interface ClientService {
    ClientDTO createClient(ClientDTO clientDTO);
    ClientDTO updateClient(Long clientID,ClientDTO clientDTO);
    String deleteClient(Long clientID);
    ClientDTO getClient(Long clientID);
    List<ClientDTO> getAllClients();
}
