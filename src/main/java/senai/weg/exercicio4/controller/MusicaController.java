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
import senai.weg.exercicio4.dto.musica.MusicaRequest;
import senai.weg.exercicio4.dto.musica.MusicaResponse;
import senai.weg.exercicio4.service.MusicaService;

@RestController
@RequestMapping("musica")
@RequiredArgsConstructor
public class MusicaController {

    private final MusicaService musicaService;

    @PostMapping("/register")
    public ResponseEntity<MusicaResponse> create(@RequestBody MusicaRequest musicaRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(musicaService.create(musicaRequest));
    }

    @GetMapping("/list")
    public ResponseEntity<List<MusicaResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(musicaService.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<MusicaResponse> findById(@PathVariable long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(musicaService.findById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<MusicaResponse> update(@PathVariable long id,
            @RequestBody MusicaRequest musicaRequest) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(musicaService.update(id, musicaRequest));

    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        musicaService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

    @PostMapping("/{musicaId}/playlist/{playlistId}")
    public ResponseEntity<MusicaResponse> adicionarPlaylist(@PathVariable long musicaId,
            @PathVariable long playlistId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(musicaService.adicionarPlaylist(musicaId, playlistId));
    }

}
