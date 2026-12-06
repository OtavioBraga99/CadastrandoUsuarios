package dev.portfolio.cadastrandousuarios.repositorys;

import dev.portfolio.cadastrandousuarios.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <UserModel, Long> {
}
