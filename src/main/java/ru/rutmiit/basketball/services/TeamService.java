package ru.rutmiit.basketball.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.rutmiit.basketball.dto.AddTeamDto;
import ru.rutmiit.basketball.dto.TeamSummary;

import java.util.List;
import java.util.UUID;

public interface TeamService {

    List<TeamSummary> allTeams();

    TeamSummary teamDetails(String teamName);

    TeamSummary teamDetails(UUID id);

    TeamSummary addTeam(AddTeamDto dto);

    TeamSummary updateTeam(UUID id, AddTeamDto source);

    void removeTeam(UUID id);

    Page<TeamSummary> allTeamsPaginated(Pageable pageable);

    void addTeams(List<AddTeamDto> forms);

    void updateTeam(String originalName, AddTeamDto dto);

    void removeTeam(String teamName);
}
