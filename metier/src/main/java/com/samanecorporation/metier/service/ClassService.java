package com.samanecorporation.metier.service;

import com.samanecorporation.metier.dao.RepositoryImpl;
import com.samanecorporation.metier.entity.ClassEntity;
import com.samanecorporation.metier.entity.SectorEntity;

import java.util.List;

public class ClassService {

    private final RepositoryImpl<ClassEntity> classDao = new RepositoryImpl<>();
    private final RepositoryImpl<SectorEntity> sectorDao = new RepositoryImpl<>();

    public List<ClassEntity> getAll() {
        return classDao.list(new ClassEntity());
    }

    public ClassEntity get(long id) {
        return classDao.get(id, new ClassEntity());
    }

    public boolean save(ClassEntity entity, Long sectorId) {
        if(sectorId == null) {
            throw new IllegalArgumentException("Le secteur associé doit avoir un ID valide.");
        }

        SectorEntity sector = sectorDao.get(sectorId, new SectorEntity());
        if(sector == null) {
            throw new IllegalArgumentException("Le secteur associé doit avoir un ID valide.");
        }

        entity.setSector(sector);
        return classDao.save(entity);
    }

    public boolean update(ClassEntity entity, Long sectorId) {
        if(entity.getId() == null) {
            throw new IllegalArgumentException("L'ID de la classe est requis pour la mise à jour.");
        }
        if(sectorId == null) {
            throw new IllegalArgumentException("Le secteur associé doit avoir un ID valide.");
        }

        SectorEntity sector = sectorDao.get(sectorId, new SectorEntity());
        if(sector == null) {
            throw new IllegalArgumentException("Le secteur associé doit avoir un ID valide.");
        }

        entity.setSector(sector);
        return classDao.update(entity);
    }

    public boolean delete(long id) {
        return classDao.delete(id, new ClassEntity());
    }
}
