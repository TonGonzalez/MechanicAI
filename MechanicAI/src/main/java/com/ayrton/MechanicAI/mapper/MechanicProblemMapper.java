package com.ayrton.MechanicAI.mapper;

import com.ayrton.MechanicAI.model.MechanicProblem;
import com.ayrton.MechanicAI.dto.MechanicProblemDTO;
import org.springframework.stereotype.Component;

@Component
public class MechanicProblemMapper {

    public MechanicProblem map(MechanicProblemDTO dto){
        MechanicProblem model = new MechanicProblem();
        model.setId(dto.getId());
        model.setDefect(dto.getDefect());

        return model;
    }

    public MechanicProblemDTO map(MechanicProblem model){
        MechanicProblemDTO dto = new MechanicProblemDTO();
        dto.setId(model.getId());
        dto.setDefect(model.getDefect());

        return dto;
    }

}
