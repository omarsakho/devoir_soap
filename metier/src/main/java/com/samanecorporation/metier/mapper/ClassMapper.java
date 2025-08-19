package com.samanecorporation.metier.mapper;

import com.samanecorporation.metier.dto.ClassDto;
import com.samanecorporation.metier.entity.ClassEntity;

import java.util.List;
import java.util.stream.Collectors;

public class ClassMapper {

    public static ClassDto toDto(ClassEntity entity) {
        if(entity == null) return null;
        Long sectorId = entity.getSector() != null ? entity.getSector().getId() : null;
        return new ClassDto(entity.getId(), entity.getName(), sectorId);
    }

    // Ne fait plus de création de SectorEntity avec juste l'ID.
    // Le service s'occupera de récupérer le secteur existant.
    public static ClassEntity toEntity(ClassDto dto) {
        if(dto == null) return null;
        ClassEntity entity = new ClassEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        return entity;
    }

    public static List<ClassDto> toDtoList(List<ClassEntity> entities) {
        return entities.stream().map(ClassMapper::toDto).collect(Collectors.toList());
    }
}
