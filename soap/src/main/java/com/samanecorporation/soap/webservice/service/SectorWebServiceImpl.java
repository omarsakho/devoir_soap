package com.samanecorporation.soap.webservice.service;

import com.samanecorporation.metier.dto.SectorDto;
import com.samanecorporation.metier.entity.SectorEntity;
import com.samanecorporation.metier.mapper.SectorMapper;
import com.samanecorporation.metier.service.SectorService;
import jakarta.jws.WebService;
import java.util.List;

@WebService(endpointInterface = "com.samanecorporation.soap.webservice.service.SectorWebService")
public class SectorWebServiceImpl implements SectorWebService {

    private final SectorService service = new SectorService();

    @Override
    public List<SectorDto> allSectors() {
        return service.getAll();
    }

    @Override
    public SectorDto getSector(long id) {
        return service.get(id);
    }

    @Override
    public SectorDto saveSector(SectorDto dto) {
        SectorEntity entity = SectorMapper.toEntity(dto);
        boolean ok = service.save(entity);
        return ok ? SectorMapper.toDto(entity) : null;
    }
}
