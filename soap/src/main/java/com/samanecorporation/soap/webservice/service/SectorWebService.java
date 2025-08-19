package com.samanecorporation.soap.webservice.service;

import com.samanecorporation.metier.dto.SectorDto;
import jakarta.jws.*;
import java.util.List;

@WebService
public interface SectorWebService {
    @WebMethod List<SectorDto> allSectors();
    @WebMethod SectorDto getSector(@WebParam(name = "id") long id);
    @WebMethod SectorDto saveSector(@WebParam(name = "sector") SectorDto dto);
}
