package io.github.paulpope.lingonova.library.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "match_exercises", schema = "library")
@PrimaryKeyJoinColumn(name = "id") // ссылается на exercises.id
public class MatchExercise extends Exercise {
    //@Transient
    //private List<Word> words =  new ArrayList<>(); //TODO: Должы браться из Lessona
}
