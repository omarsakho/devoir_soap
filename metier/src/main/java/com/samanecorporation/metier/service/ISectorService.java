package com.samanecorporation.metier.service;

import java.util.List;
import com.samanecorporation.metier.dto.SectorDto;

public interface ISectorService {
    List<SectorDto> getAll();
    SectorDto get(long id);
    boolean save(SectorDto dto);
    boolean update(SectorDto dto);
    boolean delete(long id);
}