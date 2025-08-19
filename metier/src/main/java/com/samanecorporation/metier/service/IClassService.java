package com.samanecorporation.metier.service;

import java.util.List;
import com.samanecorporation.metier.dto.ClassDto;

public interface IClassService {
    List<ClassDto> getAll();
    ClassDto get(long id);
    boolean save(ClassDto dto);
    boolean update(ClassDto dto);
    boolean delete(long id);
}
