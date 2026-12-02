package ru.rutmiit.basketball.mappers;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import ru.rutmiit.basketball.dto.*;

@Component
public class TeamMapper {
    public AddTeamDto toTeam(TeamCreateRequest source) {
        AddTeamDto result = new AddTeamDto();
        result.setName(source.name());
        result.setCity(source.city());
        result.setDescription(source.description());
        result.setFoundedYear(source.foundedYear());
        return result;
    }

    public TeamDetailsResponse toDetails(TeamSummary source) {
        return new TeamDetailsResponse(source.id(), source.name(), source.city(),
                source.description(), source.foundedYear());
    }

    public TeamSummaryResponse toSummary(TeamSummary source) {
        return new TeamSummaryResponse(source.id(), source.name(), source.city(), source.description());
    }

    public PageResponse<TeamSummaryResponse> toPage(Page<TeamSummary> source) {
        return new PageResponse<>(source.getContent().stream().map(this::toSummary).toList(),
                source.getNumber(), source.getSize(), source.getTotalElements(),
                source.getTotalPages(), source.isFirst(), source.isLast());
    }
}
