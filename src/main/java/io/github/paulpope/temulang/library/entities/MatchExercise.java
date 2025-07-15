package io.github.paulpope.temulang.library.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "match_exercises", schema = "library")
@PrimaryKeyJoinColumn(name = "id") // ссылается на exercises.id
public class MatchExercise extends Exercise {
    //@Transient
    //private List<Word> words =  new ArrayList<>(); //TODO: Должы браться из Lessona
}
