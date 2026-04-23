package org.example.service;

import org.example.dto.PlayerDTO;
import org.example.entity.Indexer;
import org.example.entity.Player;
import org.example.entity.PlayerIndex;
import org.example.repository.IndexerRepository;
import org.example.repository.PlayerIndexRepository;
import org.example.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private IndexerRepository indexerRepository;

    @Autowired
    private PlayerIndexRepository playerIndexRepository;


    public List<Indexer> getAllIndexers() {
        return indexerRepository.findAll();
    }


    public List<PlayerDTO> getAllPlayerDetails() {
        return playerIndexRepository.findAll().stream().map(pi -> new PlayerDTO(
                pi.getId(),
                pi.getPlayer().getName(),
                pi.getPlayer().getAge(),
                pi.getIndexer().getName(),
                pi.getValue()
        )).collect(Collectors.toList());
    }


    @Transactional
    public void savePlayer(String name, String age, Integer indexId, Float value) {

        Player player = new Player();
        player.setName(name);
        player.setFullName(name);
        player.setAge(age);

        Indexer indexer = indexerRepository.findById(indexId).orElse(null);
        player.setIndexer(indexer);
        playerRepository.save(player);


        PlayerIndex pi = new PlayerIndex();
        pi.setPlayer(player);
        pi.setIndexer(indexer);
        pi.setValue(value);
        playerIndexRepository.save(pi);
    }


    @Transactional
    public void deletePlayer(Integer playerIndexId) {

        PlayerIndex pi = playerIndexRepository.findById(playerIndexId).orElse(null);
        if (pi != null) {
            Integer playerId = pi.getPlayer().getPlayerId();

            playerIndexRepository.deleteById(playerIndexId);

            playerRepository.deleteById(playerId);
        }
    }

    public PlayerDTO getPlayerById(Integer playerIndexId) {

        PlayerIndex pi = playerIndexRepository.findById(playerIndexId).orElse(null);

        if (pi == null) return null;

        return new PlayerDTO(
                pi.getId(),
                pi.getPlayer().getName(),
                pi.getPlayer().getAge(),
                pi.getIndexer().getName(),
                pi.getValue()
        );
    }


    @Transactional
    public void updatePlayer(Integer playerIndexId, String name, String age, Integer indexId, Float value) {

        PlayerIndex pi = playerIndexRepository.findById(playerIndexId).orElse(null);

        if (pi != null) {

            // update Player
            Player player = pi.getPlayer();
            player.setName(name);
            player.setFullName(name);
            player.setAge(age);

            // update Indexer
            Indexer indexer = indexerRepository.findById(indexId).orElse(null);

            player.setIndexer(indexer);
            playerRepository.save(player);

            // update PlayerIndex
            pi.setIndexer(indexer);
            pi.setValue(value);

            playerIndexRepository.save(pi);
        }
    }
}