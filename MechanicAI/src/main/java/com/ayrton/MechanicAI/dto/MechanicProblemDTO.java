package com.ayrton.MechanicAI.dto;

import com.ayrton.MechanicAI.enums.Defects;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MechanicProblemDTO {

    private Long id;
    private Defects defect;
}
