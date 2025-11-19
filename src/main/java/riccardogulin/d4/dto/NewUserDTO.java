package riccardogulin.d4.dto;

import java.time.LocalDate;

public record NewUserDTO(String firstName, String lastName, String email, String password, LocalDate dateOfBirth) {
}
