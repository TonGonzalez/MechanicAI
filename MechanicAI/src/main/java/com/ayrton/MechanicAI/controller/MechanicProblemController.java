    package com.ayrton.MechanicAI.controller;


    import com.ayrton.MechanicAI.service.MechanicProblemService;
    import com.ayrton.MechanicAI.dto.MechanicProblemDTO;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/mechanic")
    public class MechanicProblemController {

        private MechanicProblemService service;

        public MechanicProblemController(MechanicProblemService service) {
            this.service = service;
        }

        //POST
        @PostMapping
        public ResponseEntity<String> create(@RequestBody MechanicProblemDTO problemDTO){
            MechanicProblemDTO newProblem = service.createProblem(problemDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("New defect successfully created: "+newProblem.getDefect()+" (ID): "+newProblem.getId());
        }

        //GET
        @GetMapping("/list")
        public ResponseEntity<List<MechanicProblemDTO>>list(){
            List<MechanicProblemDTO> problems =  service.list();
            return ResponseEntity.ok(problems);
        }

        //UPDATE
        @PutMapping("/update/{id}")
        public ResponseEntity<?> update( @PathVariable Long id,@RequestBody MechanicProblemDTO upMechanicProblem){
            MechanicProblemDTO existingProblem = service.findId(id);
            if (existingProblem  == null){
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Defect with ID: "+id+" not found");
            }
            MechanicProblemDTO mechanicProblem = service.update(id, upMechanicProblem);
            return ResponseEntity.ok(mechanicProblem);
        }

        //DELETE
        @DeleteMapping("/delete/{id}")
        public ResponseEntity<Void> deleteID(@PathVariable Long id) {
            service.deleteProblem(id);
            return ResponseEntity.noContent().build();
        }



    }
