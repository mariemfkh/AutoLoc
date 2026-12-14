package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.entities.Client;

import java.util.List;

/**
 * Mapper MapStruct : l'implementation (ClientMapperImpl) est generee a la compilation
 * et injectee comme bean Spring grace a componentModel = "spring".
 */
@Mapper(componentModel = "spring", imports = java.time.LocalDate.class)
public interface ClientMapper {

    // RequestDto -> Entite : champs techniques ignores, date d'inscription = aujourd'hui
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "dateInscription", expression = "java(LocalDate.now())")
    Client toEntity(ClientRequestDto dto);

    // Entite -> ResponseDto : idClient (entite) renomme en id (DTO)
    @Mapping(target = "id", source = "idClient")
    ClientResponseDto toResponseDto(Client client);

    List<ClientResponseDto> toResponseDtoList(List<Client> clients);
}
