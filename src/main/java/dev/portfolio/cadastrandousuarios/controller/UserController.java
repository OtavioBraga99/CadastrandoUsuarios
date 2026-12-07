package dev.portfolio.cadastrandousuarios.controller;

import dev.portfolio.cadastrandousuarios.dto.UserRequestDTO;
import dev.portfolio.cadastrandousuarios.dto.UserResponseDTO;
import dev.portfolio.cadastrandousuarios.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service = service;
    }

    @PostMapping //Register users || Cadastra usuários
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO save(@Valid @RequestBody UserRequestDTO dto){
        return service.save(dto);
    }

    @GetMapping //Returns all users || Retorna todos os usuários
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponseDTO> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}") //Searches users by ID || Busca usuários por ID
    @ResponseStatus(HttpStatus.OK)
    public UserResponseDTO findById(@PathVariable Long id){
        return service.findById(id);
    }

    @PutMapping("/{id}") //Updates users by ID || Atualiza usuários por ID
    @ResponseStatus(HttpStatus.OK)
    public UserResponseDTO update(@PathVariable Long id, @Valid @RequestBody UserRequestDTO dto){
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}") //Deletes users by ID || Deleta usuários por ID
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
