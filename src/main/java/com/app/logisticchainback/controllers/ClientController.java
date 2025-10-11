package com.app.logisticchainback.controllers;

import com.app.logisticchainback.dtos.ClientDTO;
import com.app.logisticchainback.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/clients")
@CrossOrigin("*")
public class ClientController {
    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientDTO> createClient(@RequestBody ClientDTO clientDTO) {
        ClientDTO savedClientDTO = clientService.createClient(clientDTO);
        return new ResponseEntity<>(savedClientDTO,  HttpStatus.CREATED);
    }
    @PutMapping("{id}")
    public ResponseEntity<ClientDTO> updateClient(@PathVariable Long id, @RequestBody ClientDTO clientDTO){
        ClientDTO savedClientDTO = clientService.updateClient(id, clientDTO);
        return new ResponseEntity<>(savedClientDTO,  HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<ClientDTO>> getAllClients(){
        List<ClientDTO> clientDTOS = clientService.getAllClients();
        return ResponseEntity.ok(clientDTOS);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ClientDTO> deleteClient(@PathVariable Long id){
        clientService.deleteClient(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("{id}")
    public ResponseEntity<ClientDTO> getClientById(@PathVariable Long id){
        ClientDTO clientDTO = clientService.getClient(id);
        return ResponseEntity.ok(clientDTO);
    }
}
