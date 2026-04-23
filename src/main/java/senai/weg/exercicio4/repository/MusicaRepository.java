package senai.weg.exercicio4.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import senai.weg.exercicio4.model.Musica;

public interface MusicaRepository extends JpaRepository<Musica, Long> {

}
