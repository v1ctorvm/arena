package com.arena.tournaments;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tournaments")
public class TournamentController {

    private final TournamentService service;
    public TournamentController(TournamentService service){
        this.service = service;
    }

    @GetMapping("")
    public ResponseEntity<List<Tournament>> getTournaments(){
        return ResponseEntity.ok(service.getTournaments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTournament(@PathVariable Long id) {
        Optional<Tournament> tournament = service.getTournament(id);

        return ResponseEntity.of(tournament);
    }

    @PostMapping("")
    public ResponseEntity<?> postTournament(@RequestBody @Valid Tournament tournament) {

        Tournament model = service.createTournament(tournament);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(model);

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTournament(@PathVariable Long id, @RequestBody @Valid Tournament actualizedTournament) {
        Optional<Tournament> tournament = service.updateTournament(id,actualizedTournament);

        return ResponseEntity.of(tournament);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTournament(@PathVariable Long id){
        Optional<Tournament> tournament = service.deleteTournament(id);

        if (tournament.isPresent()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

}
