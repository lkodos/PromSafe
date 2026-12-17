package ru.lkodos.promsafe.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.lkodos.promsafe.dto.GroupNameDto;
import ru.lkodos.promsafe.model.Group;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {

    @Query("SELECT new ru.lkodos.promsafe.dto.GroupNameDto(g.id, g.name) FROM Group g ORDER BY g.id")
    List<GroupNameDto> findAllGroupNames();
}
