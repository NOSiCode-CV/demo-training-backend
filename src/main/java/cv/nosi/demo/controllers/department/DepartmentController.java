/* THIS FILE WAS GENERATED AUTOMATICALLY BY iGRP STUDIO. */
/* DO NOT MODIFY IT BECAUSE IT COULD BE REWRITTEN AT ANY TIME */

package cv.nosi.demo.controllers.department;

import cv.igrp.framework.stereotype.IgrpController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import cv.nosi.demo.dto.DepartmentCreateRequestDTO;
import cv.nosi.demo.dto.DepartmentResponseDTO;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import cv.nosi.demo.dto.DepartmentListResponseDTO;
import cv.nosi.demo.dto.DepartmentUpdateRequestDTO;

@IgrpController
@RestController
@RequestMapping(path = "api")
@Tag(
    name = "Departament",
    description = "Department Resource"
)
public class DepartmentController {

  private final IDepartmentService departmentService;

  public DepartmentController(IDepartmentService departmentService){
    this.departmentService = departmentService;
  }
   @PostMapping(
   value = "departments"
  )
  @Operation(
    summary = "Create department",
    description = "Create department",
    responses = {
      @ApiResponse(
          responseCode = "200",
          
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(
                  implementation = DepartmentResponseDTO.class,
                  type = "object")
          )
      )
    }
  )
  public ResponseEntity<DepartmentResponseDTO> createDepartment(
    @Valid @RequestBody DepartmentCreateRequestDTO createDepartmentRequest)
  {

    var response = departmentService.createDepartment(createDepartmentRequest);

      return response;
  }

   @GetMapping(
   value = "departments"
  )
  @Operation(
    summary = "Get departments",
    description = "Get departments",
    responses = {
      @ApiResponse(
          responseCode = "200",
          
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(
                  implementation = DepartmentListResponseDTO.class,
                  type = "object")
          )
      )
    }
  )
  public ResponseEntity<Page<DepartmentListResponseDTO>> getDepartments(
    @RequestParam(value = "name", required = false) String name,@ParameterObject Pageable pageable)
  {

    var response = departmentService.getDepartments(name,pageable);

      return response;
  }

   @GetMapping(
   value = "departments/{id}"
  )
  @Operation(
    summary = "Get department by id",
    description = "Get department by id",
    responses = {
      @ApiResponse(
          responseCode = "200",
          
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(
                  implementation = DepartmentResponseDTO.class,
                  type = "object")
          )
      )
    }
  )
  public ResponseEntity<DepartmentResponseDTO> getDepartmentById(
    @PathVariable(value = "id") Integer id)
  {

    var response = departmentService.getDepartmentById(id);

      return response;
  }

   @PutMapping(
   value = "departments/{id}"
  )
  @Operation(
    summary = "Update department",
    description = "Update department",
    responses = {
      @ApiResponse(
          responseCode = "200",
          
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(
                  implementation = DepartmentResponseDTO.class,
                  type = "object")
          )
      )
    }
  )
  public ResponseEntity<DepartmentResponseDTO> updateDepartment(
    @Valid @RequestBody DepartmentUpdateRequestDTO updateDepartmentRequest, @PathVariable(value = "id") Integer id)
  {

    var response = departmentService.updateDepartment(updateDepartmentRequest, id);

      return response;
  }

   @DeleteMapping(
   value = "departments/{id}"
  )
  @Operation(
    summary = "Delete department",
    description = "Delete department",
    responses = {
      @ApiResponse(
          responseCode = "204",
          
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(
                  implementation = String.class,
                  type = "String")
          )
      )
    }
  )
  public ResponseEntity<String> deleteDepartment(
    @PathVariable(value = "id") Integer id)
  {

    var response = departmentService.deleteDepartment(id);

      return response;
  }

}