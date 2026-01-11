package com.example.lab_3.mapper;

import com.example.jooq.tables.pojos.Organization;
import com.example.lab_3.dto.OrganizationDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrganizationMapper {
    OrganizationDTO toDTO(Organization organization);
    Organization toPojo(OrganizationDTO organization);
}
