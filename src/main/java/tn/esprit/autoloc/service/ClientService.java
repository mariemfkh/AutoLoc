package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface ClientService {

    ClientResponseDto create(ClientRequestDto clientRequestDto);

    ClientResponseDto getById(Long id);

    List<ClientResponseDto> getAll();

    void delete(Long id);
}
