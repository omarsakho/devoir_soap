package com.samanecorporation.soap.webservice.service;

import com.samanecorporation.metier.dto.ClassDto;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface ClassWebService {

    @WebMethod List<ClassDto> allClasses();

    @WebMethod ClassDto getClass(@WebParam(name = "id") long id);

    @WebMethod ClassDto saveClass(@WebParam(name = "class") ClassDto dto);

    @WebMethod ClassDto updateClass(@WebParam(name = "class") ClassDto dto);

    @WebMethod boolean deleteClass(@WebParam(name = "id") long id);
}
