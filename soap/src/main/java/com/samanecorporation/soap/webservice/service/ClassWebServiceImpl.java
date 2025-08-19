package com.samanecorporation.soap.webservice.service;

import com.samanecorporation.metier.dto.ClassDto;
import com.samanecorporation.metier.entity.ClassEntity;
import com.samanecorporation.metier.mapper.ClassMapper;
import com.samanecorporation.metier.service.ClassService;
import jakarta.jws.WebService;

import java.util.List;
import java.util.stream.Collectors;

@WebService(endpointInterface = "com.samanecorporation.soap.webservice.service.ClassWebService")
public class ClassWebServiceImpl implements ClassWebService {

    private final ClassService service = new ClassService();

    @Override
    public List<ClassDto> allClasses() {
        return service.getAll().stream()
                .map(ClassMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ClassDto getClass(long id) {
        return ClassMapper.toDto(service.get(id));
    }

    @Override
    public ClassDto saveClass(ClassDto dto) {
        ClassEntity entity = ClassMapper.toEntity(dto);
        boolean ok = service.save(entity, dto.getSectorId());
        return ok ? ClassMapper.toDto(entity) : null;
    }

    @Override
    public ClassDto updateClass(ClassDto dto) {
        ClassEntity entity = ClassMapper.toEntity(dto);
        boolean ok = service.update(entity, dto.getSectorId());
        return ok ? ClassMapper.toDto(entity) : null;
    }

    @Override
    public boolean deleteClass(long id) {
        return service.delete(id);
    }
}
