package cv.nosi.demo.controllers.department;

import cv.nosi.demo.dto.DepartmentCreateRequestDTO;
import cv.nosi.demo.dto.DepartmentResponseDTO;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import cv.nosi.demo.dto.DepartmentListResponseDTO;
import cv.nosi.demo.dto.DepartmentUpdateRequestDTO;
import org.springframework.http.ResponseEntity;

public interface IDepartmentService {
  ResponseEntity<DepartmentResponseDTO> createDepartment(DepartmentCreateRequestDTO createDepartmentRequest);
  ResponseEntity<Page<DepartmentListResponseDTO>> getDepartments(String name,Pageable pageable);
  ResponseEntity<DepartmentResponseDTO> getDepartmentById(Integer id);
  ResponseEntity<DepartmentResponseDTO> updateDepartment(DepartmentUpdateRequestDTO updateDepartmentRequest, Integer id);
  ResponseEntity<String> deleteDepartment(Integer id);
}