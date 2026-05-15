package pe.edu.vallegrande.nexusGames.service;

import org.springframework.stereotype.Service;
import pe.edu.vallegrande.nexusGames.model.Game;
import pe.edu.vallegrande.nexusGames.repository.GameRepository;

import java.util.List;

@Service
public class GameService {

    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    public List<Game> getAll() {
        return repository.findAll();
    }

    public Game save(Game game) {
        return repository.save(game);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
