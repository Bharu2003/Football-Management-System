package com.example.football.service;

import com.example.football.model.Player;
import com.example.football.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlayerService {

    private final PlayerRepository repository;

    public PlayerService(PlayerRepository repository) {
        this.repository = repository;
    }

    public List<Player> getAllPlayers() {
        return repository.findAll();
    }

    public Optional<Player> getPlayerById(Long id) {
        return repository.findById(id);
    }

    public Player addPlayer(Player player) {
        return repository.save(player);
    }

    public Player updatePlayer(Long id, Player playerDetails) {
        return repository.findById(id).map(player -> {
            player.setName(playerDetails.getName());
            player.setPosition(playerDetails.getPosition());
            player.setAge(playerDetails.getAge());
            return repository.save(player);
        }).orElseThrow(() -> new RuntimeException("Player not found with id " + id));
    }

    public void deletePlayer(Long id) {
        repository.deleteById(id);
    }
}
