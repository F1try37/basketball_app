package ru.rutmiit.basketball.web.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.rutmiit.basketball.dto.*;
import ru.rutmiit.basketball.mappers.TeamMapper;
import ru.rutmiit.basketball.services.TeamService;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/teams", produces = MediaType.APPLICATION_JSON_VALUE)
public class TeamRestController {
    private final TeamService teamService;
    private final TeamMapper teamMapper;

    public TeamRestController(TeamService teamService, TeamMapper teamMapper) {
        this.teamService = teamService;
        this.teamMapper = teamMapper;
    }

    @GetMapping
    public PageResponse<TeamSummaryResponse> teams(
            @RequestParam(defaultValue = "0") @Min(0) @Max(1000000) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {
        var request = PageRequest.of(page, size, Sort.by("name").and(Sort.by("id")));
        return teamMapper.toPage(teamService.allTeamsPaginated(request));
    }

    @GetMapping("/{id}")
    public TeamDetailsResponse team(@PathVariable UUID id) {
        return teamMapper.toDetails(teamService.teamDetails(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TeamDetailsResponse> create(@Valid @RequestBody TeamCreateRequest request) {
        var created = teamMapper.toDetails(teamService.addTeam(teamMapper.toTeam(request)));
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public TeamDetailsResponse replace(@PathVariable UUID id,
                                          @Valid @RequestBody TeamCreateRequest request) {
        return teamMapper.toDetails(teamService.updateTeam(id, teamMapper.toTeam(request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        teamService.removeTeam(id);
        return ResponseEntity.noContent().build();
    }
}
