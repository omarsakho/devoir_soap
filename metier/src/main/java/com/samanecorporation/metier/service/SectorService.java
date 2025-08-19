package com.samanecorporation.metier.service;

import com.samanecorporation.metier.dao.RepositoryImpl;
import com.samanecorporation.metier.dto.SectorDto;
import com.samanecorporation.metier.entity.SectorEntity;
import com.samanecorporation.metier.mapper.SectorMapper;

import java.util.List;
import java.util.stream.Collectors;

public class SectorService {

    private final RepositoryImpl<SectorEntity> dao = new RepositoryImpl<>();

    public List<SectorDto> getAll() {
        return dao.list(new SectorEntity())
                .stream()
                .map(SectorMapper::toDto)
                .collect(Collectors.toList());
    }

    public SectorDto get(long id) {
        return SectorMapper.toDto(dao.get(id, new SectorEntity()));
    }

    public boolean save(SectorEntity entity) {
        return dao.save(entity);
    }

    public boolean update(SectorEntity entity) {
        return dao.update(entity);
    }

    public boolean delete(long id) {
        return dao.delete(id, new SectorEntity());
    }
}
