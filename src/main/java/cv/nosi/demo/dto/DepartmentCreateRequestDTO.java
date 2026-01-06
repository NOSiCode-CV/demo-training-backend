/* THIS FILE WAS GENERATED AUTOMATICALLY BY iGRP STUDIO. */
/* DO NOT MODIFY IT BECAUSE IT COULD BE REWRITTEN AT ANY TIME */

package cv.nosi.demo.dto;

import cv.igrp.framework.stereotype.IgrpDTO;
import jakarta.validation.*;
import jakarta.validation.constraints.*;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@IgrpDTO
public class DepartmentCreateRequestDTO  {

    @NotBlank(message = "The field <code> is required")
	@Size(max = 50, message = "The field length <code> cannot be more than 50 characters")
    private String code ;

    @NotBlank(message = "The field <name> is required")
	@Size(max = 255, message = "The field length <name> cannot be more than 255 characters")
    private String name ;

    @Size(max = 255, message = "The field length <description> cannot be more than 255 characters")
    private String description ;

    
    private boolean active ;

}