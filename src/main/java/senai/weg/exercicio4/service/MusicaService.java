package senai.weg.exercicio4.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio4.dto.musica.MusicaRequest;
import senai.weg.exercicio4.dto.musica.MusicaResponse;
import senai.weg.exercicio4.mapper.MusicaMapper;
import senai.weg.exercicio4.model.Musica;
import senai.weg.exercicio4.model.Playlist;
import senai.weg.exercicio4.repository.MusicaRepository;
import senai.weg.exercicio4.repository.PlaylistRepository;

@Service
@RequiredArgsConstructor
public class MusicaService {

    private final MusicaRepository musicaRepository;
    private final MusicaMapper musicaMapper;
    private final PlaylistRepository playlistRepository;

    public MusicaResponse create(MusicaRequest musicaRequest) {

        Musica musica = musicaMapper.toEntity(musicaRequest);

        Musica musicaSalvo = musicaRepository.save(musica);

        MusicaResponse musicaResponse = musicaMapper.toResponse(musicaSalvo);

        return musicaResponse;

    }

    public List<MusicaResponse> listAll() {
        List<Musica> musicas = musicaRepository.findAll();

        if (musicas.isEmpty()) {
            throw new RuntimeException("nao existe nenhuma Musica cadastrada");
        } else {
            List<MusicaResponse> dtos = new ArrayList<>();

            for (Musica musica : musicas) {
                dtos.add(musicaMapper.toResponse(musica));
            }
            return dtos;
        }

    }

    public MusicaResponse findById(long id) {

        Musica musica = musicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Musica com esse id"));

        return musicaMapper.toResponse(musica);
    }

    public MusicaResponse update(long id, MusicaRequest musicaRequest) {

        Musica musica = musicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Musica com esse id"));

        musica.setNome(musicaRequest.nome());
        musica.setArtista(musicaRequest.artista());

        Musica musicaSalvo = musicaRepository.save(musica);

        return musicaMapper.toResponse(musicaSalvo);

    }

    public void delete(long id) {

        Musica musica = musicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Musica com esse id"));

        musicaRepository.delete(musica);

    }

    public MusicaResponse adicionarPlaylist(long MusicaId, long musicaId) {

        Playlist playlist = playlistRepository.findById(MusicaId)
                .orElseThrow(() -> new RuntimeException("Playlist não encontrado"));

        Musica musica = musicaRepository.findById(musicaId)
                .orElseThrow(() -> new RuntimeException("Musica não encontrado"));

        playlist.getMusicas().add(musica);
        musica.getPlaylist().add(playlist);

        Musica musicaSalvo = musicaRepository.save(musica);

        return musicaMapper.toResponse(musicaSalvo);
    }
}
