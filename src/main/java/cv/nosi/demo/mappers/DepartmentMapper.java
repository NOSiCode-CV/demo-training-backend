package cv.nosi.demo.mappers;

import cv.nosi.demo.dto.*;
import cv.nosi.demo.models.department.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

  public Department toEntity(DepartmentCreateRequestDTO dto) {
    Department entity = new Department();
    entity.setCode(dto.getCode());
    entity.setName(dto.getName());
    entity.setDescription(dto.getDescription());
    entity.setActive(dto.isActive());
    return entity;
  }

  public void updateEntity(Department entity, DepartmentUpdateRequestDTO dto) {
    entity.setName(dto.getName());
    entity.setDescription(dto.getDescription());
    entity.setActive(dto.isActive());
  }

  public DepartmentResponseDTO toResponseDTO(Department entity) {
    DepartmentResponseDTO dto = new DepartmentResponseDTO();
    dto.setId(entity.getId());
    dto.setCode(entity.getCode());
    dto.setName(entity.getName());
    dto.setDescription(entity.getDescription());
    dto.setActive(entity.isActive());
    return dto;
  }

  public DepartmentListResponseDTO toListDTO(Department entity) {
    return new DepartmentListResponseDTO(
        entity.getId(),
        entity.getCode(),
        entity.getName(),
        entity.isActive()
    );
  }
}
