package pe.edu.vallegrande.nexusGames.controller;

import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.nexusGames.model.Game;
import pe.edu.vallegrande.nexusGames.service.GameService;

import java.util.List;

@RestController
@RequestMapping("/games")
@CrossOrigin("*")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @GetMapping
    public List<Game> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Game create(@RequestBody Game game) {
        return service.save(game);
    }

    @PutMapping("/{id}")
    public Game update(@PathVariable Integer id, @RequestBody Game game) {
        game.setId(id);
        return service.save(game);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
