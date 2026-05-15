package pe.edu.vallegrande.nexusGames.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.vallegrande.nexusGames.model.Game;

public interface GameRepository extends JpaRepository<Game, Integer> {
}
