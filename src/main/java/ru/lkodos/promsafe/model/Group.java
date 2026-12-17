package ru.lkodos.promsafe.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "groups")
@NoArgsConstructor
@Getter
@Setter
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "group_name", nullable = false, unique = true, length = 1000)
    private String name;

    @ManyToMany(mappedBy = "groups", fetch = FetchType.LAZY)
    @OrderBy("id ASC")
    private Set<Question> questions = new HashSet<>();
}
