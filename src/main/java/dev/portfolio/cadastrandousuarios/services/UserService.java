package dev.portfolio.cadastrandousuarios.services;

import dev.portfolio.cadastrandousuarios.dto.UserRequestDTO;
import dev.portfolio.cadastrandousuarios.dto.UserResponseDTO;
import dev.portfolio.cadastrandousuarios.models.UserModel;
import dev.portfolio.cadastrandousuarios.repositorys.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.Arrays.stream;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    private UserModel toEntity(UserRequestDTO dto) {
        UserModel user = new UserModel();

        user.setNome(dto.nome());
        user.setEmail(dto.email());
        user.setIdade(dto.idade());

        return user;
    }

    private UserResponseDTO toResponse(UserModel user) {
        return new UserResponseDTO(
                user.getId(),
                user.getNome(),
                user.getEmail(),
                user.getIdade()
        );
    }

    public UserResponseDTO save(UserRequestDTO dto) {

        UserModel user = toEntity(dto);
        UserModel saveUser = repository.save(user);
        return toResponse(saveUser);
    }

    public List<UserResponseDTO> findAll() {
        return repository.findAll()
                .stream()//Allows you to go through the results || Permite percorrer os resultados
                .map(this::toResponse)//Transforms each userModel entity into UserResponseDTO || Transforma cada entidade userModel em UserResponseDTO
                .toList();//Gathers DTOs into a list || Reúne od DTOs em uma lista
    }

    public UserResponseDTO findById(Long id) {
        UserModel user = repository.findById(id).orElseThrow(() ->
                new RuntimeException("User not found with this ID: " + id));

        return toResponse(user);
    }

    public UserResponseDTO update(Long id, UserRequestDTO dto) {
        UserModel user = repository.findById(id).orElseThrow(() ->
                new RuntimeException("User not found with this ID: " + id));

        user.setNome(dto.nome());
        user.setEmail(dto.email());
        user.setIdade(dto.idade());

        UserModel updatedUser = repository.save(user);

        return toResponse(updatedUser);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("User not found with this ID: " + id);
        }
        repository.deleteById(id);
    }
}
