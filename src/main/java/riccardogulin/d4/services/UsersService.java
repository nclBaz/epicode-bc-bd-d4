package riccardogulin.d4.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import riccardogulin.d4.dto.NewUserDTO;
import riccardogulin.d4.dto.NewUserRespDTO;
import riccardogulin.d4.entities.User;
import riccardogulin.d4.exceptions.NotFoundException;
import riccardogulin.d4.exceptions.ValidationException;
import riccardogulin.d4.repositories.UsersRepository;

import java.util.List;
import java.util.UUID;

@Service
public class UsersService {
	@Autowired
	private UsersRepository usersRepository;

	public List<User> getUsers() {
		return this.usersRepository.findAll();
	}

	public NewUserRespDTO save(NewUserDTO body) {
		// E' opportuno effettuare tutta una serie di controlli prima di salvare nella tabella
		// Inoltre solitamente qua si vanno anche a valorizzare tutti quei campi server-generated

		if (body.firstName().length() < 2) throw new ValidationException("Il nome non può essere più corto di 2 caratteri");

		// TODO: Verificare che l'indirizzo email non sia già in uso

		User newUser = new User(body.firstName(), body.lastName(), body.email(), body.password(), body.dateOfBirth(),
				"https://ui-avatars.com/api/?name=" + body.firstName() + "+" + body.lastName());

		User saved = this.usersRepository.save(newUser);

		System.out.println("L'utente " + saved.getId() + " è stato correttamente salvato");

		return new NewUserRespDTO(saved.getId());
	}

	public User findById(UUID userId) {
//		Optional<User> found = this.usersRepository.findById(userId);
//
//		if (found.isPresent()) {
//			return found.get();
//		} else {
//			throw new NotFoundException(userId);
//		}
		return this.usersRepository.findById(userId).orElseThrow(() -> new NotFoundException(userId));
	}

	public User findByIdAndUpdate(UUID userId, NewUserDTO body) {
		// 1. Find By Id
		User found = this.findById(userId);

		// TODO: 2. Faccio eventuali controlli

		// 3. Modifico l'oggetto
		found.setFirstName(body.firstName());
		found.setLastName(body.lastName());
		found.setEmail(body.email());
		found.setPassword(body.password());
		found.setDateOfBirth(body.dateOfBirth());
		found.setAvatarURL("https://ui-avatars.com/api/?name=" + body.firstName() + "+" + body.lastName());

		// 4. Salvo
		return this.usersRepository.save(found);
	}

	public void findByIdAndDelete(UUID userId) {
		User found = this.findById(userId);
		this.usersRepository.delete(found);
	}
}
