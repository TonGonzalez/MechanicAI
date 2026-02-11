package com.ayrton.MechanicAI.model;

import com.ayrton.MechanicAI.enums.Defects;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mechanic_problem")
@NoArgsConstructor
@AllArgsConstructor
public class MechanicProblem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Enumerated(EnumType.STRING)
    @Column(name = "defect")
    private Defects defect;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Defects getDefect() {
        return defect;
    }

    public void setDefect(Defects defect) {
        this.defect = defect;
    }
}
