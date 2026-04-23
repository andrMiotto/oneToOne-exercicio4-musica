package senai.weg.exercicio4.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio4.dto.playlist.PlaylistRequest;
import senai.weg.exercicio4.dto.playlist.PlaylistResponse;
import senai.weg.exercicio4.service.PlaylistService;

@RestController("playlist")
@RequestMapping
@RequiredArgsConstructor
public class PlaylistController {

    private final PlaylistService playlistService;

    @PostMapping("/register")
    public ResponseEntity<PlaylistResponse> create(@RequestBody PlaylistRequest playlistRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(playlistService.create(playlistRequest));
    }

    @GetMapping("/list")
    public ResponseEntity<List<PlaylistResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(playlistService.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<PlaylistResponse> findById(@PathVariable long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(playlistService.findById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PlaylistResponse> update(@PathVariable long id,
            @RequestBody PlaylistRequest PlaylistRequest) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(playlistService.update(id, PlaylistRequest));

    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        playlistService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

    @PostMapping("/{alunoId}/curso/{cursoId}")
    public ResponseEntity<PlaylistResponse> adicionarCurso(@PathVariable long playlistId,
            @PathVariable long musicaId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(playlistService.adicionarMusica(playlistId, musicaId));
    }

}
