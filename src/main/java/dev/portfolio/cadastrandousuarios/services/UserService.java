package dev.portfolio.cadastrandousuarios.services;

import dev.portfolio.cadastrandousuarios.models.UserModel;
import dev.portfolio.cadastrandousuarios.repositorys.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserModel save(UserModel user){
        return repository.save(user);
    }

    public List<UserModel> findAll() {
        return repository.findAll();
    }

    public UserModel findById(Long id){
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found with this ID: " + id));
    }

    public UserModel update(Long id, UserModel user){
        UserModel userExisting = findById(id);

        userExisting.setNome(user.getNome());
        userExisting.setEmail(user.getEmail());
        userExisting.setIdade(user.getIdade());

        return repository.save(userExisting);
    }

    public void delete(Long id){
        if(!repository.existsById(id)) {
            throw new RuntimeException("User not found with this ID: " + id);
        }
        repository.deleteById(id);
    }
}
