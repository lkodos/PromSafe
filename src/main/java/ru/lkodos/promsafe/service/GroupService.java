package ru.lkodos.promsafe.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.lkodos.promsafe.dto.GroupNameDto;
import ru.lkodos.promsafe.repository.GroupRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GroupService {

    private final GroupRepository groupRepository;

    public List<GroupNameDto> getAllGroupNames() {
        return groupRepository.findAllGroupNames();
    }
}
