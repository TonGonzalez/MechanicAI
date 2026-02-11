package com.ayrton.MechanicAI.service;
import com.ayrton.MechanicAI.model.MechanicProblem;
import com.ayrton.MechanicAI.repository.MechanicProblemRepository;
import com.ayrton.MechanicAI.dto.MechanicProblemDTO;
import jakarta.transaction.Transactional;
import com.ayrton.MechanicAI.mapper.MechanicProblemMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MechanicProblemService {

    private final MechanicProblemRepository repository;
    private final MechanicProblemMapper mapper;

    public MechanicProblemService(MechanicProblemRepository repository, MechanicProblemMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    //Save/create the problem
    public MechanicProblemDTO createProblem(MechanicProblemDTO mechanicProblemDTO) {
        MechanicProblem mechanicProblem = mapper.map(mechanicProblemDTO);
        mechanicProblem = repository.save(mechanicProblem);
        return mapper.map(mechanicProblem);

    }

    //List problemns
    public List<MechanicProblemDTO>list(){
        List<MechanicProblem> defects = repository.findAll();
        return defects.stream()
                .map(mapper::map)
                .collect(Collectors.toList());
    }

    //List for ID
    public MechanicProblemDTO findId(Long id){
    Optional<MechanicProblem> listById = repository.findById(id);
    return listById.map(mapper::map)
            .orElse(null);
    }

    //Update problems
    @Transactional
    public MechanicProblemDTO update(Long id ,MechanicProblemDTO  mechanicProblemDTO){
        Optional<MechanicProblem> optionalMechanicProblem = repository.findById(id);
        if (optionalMechanicProblem.isEmpty()){
            return null;
        }
        MechanicProblem mechanicProblem = optionalMechanicProblem.get();
        mechanicProblem.setDefect(mechanicProblemDTO.getDefect());
        MechanicProblem savedNewProblem = repository.save(mechanicProblem);
        return mapper.map(savedNewProblem);
    }

    //Delete problem
    public void deleteProblem(Long id){
        repository.deleteById(id);
    }
}
