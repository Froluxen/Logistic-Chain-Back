package com.app.logisticchainback.mapperdtos;

import com.app.logisticchainback.dtos.ClientDTO;
import com.app.logisticchainback.entities.Client;

public class ClientMapper {
    public static ClientDTO mapClienttoClientDTO(Client customer) {
        return new ClientDTO(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                customer.getAddress()
        );
    }
    public static Client mapClientDTOtoClient(ClientDTO cliientDTO) {
        Client client = new Client();
        client.setId(cliientDTO.getId());
        client.setFirstName(cliientDTO.getFirstName());
        client.setLastName(cliientDTO.getLastName());
        client.setEmail(cliientDTO.getEmail());
        client.setPhoneNumber(cliientDTO.getPhoneNumber());
        client.setAddress(cliientDTO.getAddress());
        return client;
    }
}
