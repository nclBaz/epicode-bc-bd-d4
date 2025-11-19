package riccardogulin.d4.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import riccardogulin.d4.dto.NewUserDTO;
import riccardogulin.d4.dto.NewUserRespDTO;
import riccardogulin.d4.entities.User;
import riccardogulin.d4.services.UsersService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UsersController {
	@Autowired
	private UsersService usersService;

	@GetMapping
	public List<User> getUsers() {
		return this.usersService.getUsers();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public NewUserRespDTO createUser(@RequestBody NewUserDTO body) {
		return this.usersService.save(body);
	}

	@GetMapping("/{userId}")
	public User getUserById(@PathVariable("userId") UUID userId) {
		return this.usersService.findById(userId);
	}

	@PutMapping("/{userId}")
	public User getUserByIdAndUpdate(@PathVariable("userId") UUID userId, @RequestBody NewUserDTO body) {
		return this.usersService.findByIdAndUpdate(userId, body);

	}

	@DeleteMapping("/{userId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void getUserByIdAndDelete(@PathVariable("userId") UUID userId) {
		this.usersService.findByIdAndDelete(userId);
	}


}
