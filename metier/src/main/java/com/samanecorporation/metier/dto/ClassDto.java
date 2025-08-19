package com.samanecorporation.metier.dto;

import javax.xml.bind.annotation.*;
import java.io.Serializable;

@XmlRootElement(name="class")
@XmlAccessorType(XmlAccessType.FIELD)
public class ClassDto implements Serializable {

    private Long id;
    private String name;

    @XmlElement(name = "sectorId")
    private Long sectorId; // On ne stocke que l'ID du secteur

    public ClassDto() {}

    public ClassDto(Long id, String name, Long sectorId) {
        this.id = id;
        this.name = name;
        this.sectorId = sectorId;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getSectorId() { return sectorId; }
    public void setSectorId(Long sectorId) { this.sectorId = sectorId; }
}
