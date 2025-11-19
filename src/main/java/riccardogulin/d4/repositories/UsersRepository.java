package riccardogulin.d4.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import riccardogulin.d4.entities.User;

import java.util.UUID;

@Repository // Ulteriore specializzazione di @Component
public interface UsersRepository extends JpaRepository<User, UUID> {
	// Nelle parentesi angolari devo indicare <Classe dell' Entità di riferimento, Tipo dell'id di tale Entità>
	// Estendendo JpaRepository ottengo già un notevole numero di metodi CRUD (e non solo) già pronti all'uso
	// Eventualmente potrò aggiungere ulteriori metodi per aggiungere funzionalità custom
}
