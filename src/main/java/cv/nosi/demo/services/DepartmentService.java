package cv.nosi.demo.services;

import cv.nosi.demo.controllers.department.IDepartmentService;
import cv.nosi.demo.dto.*;
import cv.nosi.demo.mappers.DepartmentMapper;
import cv.nosi.demo.models.department.Department;
import cv.nosi.demo.models.department.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService implements IDepartmentService {

  private static final Logger LOGGER = LoggerFactory.getLogger(DepartmentService.class);

  private final DepartmentRepository repository;
  private final DepartmentMapper mapper;

  public DepartmentService(DepartmentRepository repository, DepartmentMapper mapper) {
    this.repository = repository;
    this.mapper = mapper;
  }

  @Override
  public ResponseEntity<DepartmentResponseDTO> createDepartment(
      DepartmentCreateRequestDTO request) {

    Department entity = mapper.toEntity(request);
    Department saved = repository.save(entity);

    LOGGER.info("Department created with id {}", saved.getId());

    return ResponseEntity.ok(mapper.toResponseDTO(saved));
  }

  @Override
  public ResponseEntity<Page<DepartmentListResponseDTO>> getDepartments(
      String name, Pageable pageable) {

    Page<Department> page = (name == null || name.isBlank())
        ? repository.findAll(pageable)
        : repository.findByNameContainingIgnoreCase(name, pageable);

    Page<DepartmentListResponseDTO> response =
        page.map(mapper::toListDTO);

    return ResponseEntity.ok(response);
  }

  @Override
  public ResponseEntity<DepartmentResponseDTO> getDepartmentById(Integer id) {

    Department department = repository.findByIdOrThrow(id);

    return ResponseEntity.ok(mapper.toResponseDTO(department));
  }

  @Override
  public ResponseEntity<DepartmentResponseDTO> updateDepartment(
      DepartmentUpdateRequestDTO request, Integer id) {

    Department department = repository.findByIdOrThrow(id);

    mapper.updateEntity(department, request);

    Department updated = repository.save(department);

    LOGGER.info("Department updated with id {}", id);

    return ResponseEntity.ok(mapper.toResponseDTO(updated));
  }

  @Override
  public ResponseEntity<String> deleteDepartment(Integer id) {

    if (!repository.existsById(id)) {
      throw new RuntimeException("Department not found");
    }

    repository.deleteById(id);

    LOGGER.info("Department deleted with id {}", id);

    return ResponseEntity.noContent().build();
  }
}
