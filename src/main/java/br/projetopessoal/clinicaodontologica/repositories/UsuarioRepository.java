package br.projetopessoal.clinicaodontologica.repositories;

import br.projetopessoal.clinicaodontologica.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> { }
