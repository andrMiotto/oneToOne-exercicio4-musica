package senai.weg.exercicio4.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import senai.weg.exercicio4.model.Playlist;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {

}
