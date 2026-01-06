package cv.nosi.demo.models.department;

import cv.nosi.demo.exceptions.IgrpResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import org.springframework.http.HttpStatus;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends
    JpaRepository<Department, Integer>,
    JpaSpecificationExecutor<Department> {

  default Department findByIdOrThrow(Integer id) {
    return this.findById(id)
        .orElseThrow(() -> IgrpResponseStatusException.of(HttpStatus.NOT_FOUND, "Department not found for id: " + id));
  }

  Page<Department> findByNameContainingIgnoreCase(String name, Pageable pageable);

}
