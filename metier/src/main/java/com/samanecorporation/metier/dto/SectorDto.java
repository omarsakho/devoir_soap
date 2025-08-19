package com.samanecorporation.metier.dto;

import javax.xml.bind.annotation.*;
import java.io.Serializable;

@XmlRootElement(name="sector")
@XmlAccessorType(XmlAccessType.FIELD)
public class SectorDto implements Serializable {
    private Long id;
    private String name;

    public SectorDto() {}
    public SectorDto(Long id, String name) { this.id = id; this.name = name; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
