package com.samanecorporation.metier.mapper;

import com.samanecorporation.metier.dto.SectorDto;
import com.samanecorporation.metier.entity.SectorEntity;

public class SectorMapper {
    public static SectorDto toDto(SectorEntity entity) {
        if(entity == null) return null;
        return new SectorDto(entity.getId(), entity.getName());
    }

    public static SectorEntity toEntity(SectorDto dto) {
        if(dto == null || dto.getName() == null || dto.getName().isBlank())
            throw new IllegalArgumentException("Le nom du secteur ne peut pas être vide");
        SectorEntity entity = new SectorEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName().trim());
        return entity;
    }
}
