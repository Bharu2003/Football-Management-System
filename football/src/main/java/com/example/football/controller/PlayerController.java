package com.example.football.controller;

import com.example.football.model.Player;
import com.example.football.service.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    private final PlayerService service;

    public PlayerController(PlayerService service) {
        this.service = service;
    }

    // GET all players
    @GetMapping
    public ResponseEntity<List<Player>> getAllPlayers() {
        return ResponseEntity.ok(service.getAllPlayers());
    }

    // GET player by id
    @GetMapping("/{id}")
    public ResponseEntity<Player> getPlayerById(@PathVariable Long id) {
        return service.getPlayerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST create player
    @PostMapping
    public Player addPlayer(@RequestBody Player player) {
        System.out.println("DEBUG PLAYER: " + player.getName());
        return service.addPlayer(player);
    }


    // PUT update player
    @PutMapping("/{id}")
    public ResponseEntity<Player> updatePlayer(
            @PathVariable Long id,
            @RequestBody Player player) {

        Player updatedPlayer = service.updatePlayer(id, player);
        return ResponseEntity.ok(updatedPlayer);
    }

    // DELETE player
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlayer(@PathVariable Long id) {
        service.deletePlayer(id);
        return ResponseEntity.ok("Player deleted successfully with id " + id);
    }
}
