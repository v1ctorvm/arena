package com.arena.tournaments;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TournamentService {

    private final TournamentRepository repository;

    public TournamentService(TournamentRepository repository) {
        this.repository = repository;
    }

    public List<Tournament> getTournaments() {
        return List.copyOf(repository.findAll());
    }

    public Optional<Tournament> getTournament(Long id){
        return repository.findById(id);
    }

    public Tournament createTournament(Tournament tournament) {

        validateTournamentName(tournament.getName());

        return repository.save(tournament);
    }

    @Transactional
    public Optional<Tournament> updateTournament(Long id, Tournament tournamentModel){

        validateTournamentName(tournamentModel.getName());

        Optional<Tournament> tournament = repository.findById(id);

        tournament.ifPresent(existing -> {
            existing.setName(tournamentModel.getName());
            existing.setGame(tournamentModel.getGame());
            existing.setStatus(tournamentModel.getStatus());

        });
        return tournament;
    }

    public Optional<Tournament> deleteTournament(Long id){
        Optional<Tournament> tournament = getTournament(id);

        tournament.ifPresent(t ->
                repository.deleteById(id));

        return tournament;
    }

    private void validateTournamentName(String name){
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Empty name");
        }
    }
}
