package pe.edu.upc.shareway.tripplanning.trip.web;

import java.math.BigDecimal;
import java.util.UUID;
import pe.edu.upc.shareway.tripplanning.trip.domain.MatchProposal;
import pe.edu.upc.shareway.tripplanning.trip.domain.MatchProposalStatus;
import pe.edu.upc.shareway.tripplanning.trip.domain.TripRequest;

/** Trip request details the owning driver needs before accepting a group. */
public record DriverGroupProposalResponse(
    UUID id,
    UUID groupId,
    UUID requestId,
    String originLabel,
    String destinationLabel,
    BigDecimal originLat,
    BigDecimal originLng,
    BigDecimal destinationLat,
    BigDecimal destinationLng,
    java.time.LocalDate travelDate,
    java.time.LocalTime earliestDeparture,
    int seatsRequested,
    BigDecimal estimatedFare,
    int estimatedDurationMinutes,
    MatchProposalStatus status
) {
  public static DriverGroupProposalResponse from(MatchProposal proposal) {
    TripRequest request = proposal.getTripRequest();
    return new DriverGroupProposalResponse(
        proposal.getId(),
        proposal.getDriverAvailability().getId(),
        request.getId(),
        request.getOriginLabel(),
        request.getDestinationLabel(),
        request.getOriginLat(),
        request.getOriginLng(),
        request.getDestinationLat(),
        request.getDestinationLng(),
        request.getTravelDate(),
        request.getEarliestDeparture(),
        request.getSeatsRequested(),
        proposal.getEstimatedFare(),
        proposal.getEstimatedDurationMinutes(),
        proposal.getStatus()
    );
  }
}
