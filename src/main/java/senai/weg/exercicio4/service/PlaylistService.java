package senai.weg.exercicio4.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio4.dto.playlist.PlaylistRequest;
import senai.weg.exercicio4.dto.playlist.PlaylistResponse;
import senai.weg.exercicio4.mapper.PlaylistMapper;
import senai.weg.exercicio4.model.Musica;
import senai.weg.exercicio4.model.Playlist;
import senai.weg.exercicio4.repository.MusicaRepository;
import senai.weg.exercicio4.repository.PlaylistRepository;

@Service
@RequiredArgsConstructor
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final PlaylistMapper playlistMapper;
    private final MusicaRepository musicaRepository;

    public PlaylistResponse create(PlaylistRequest playlistRequest) {

        Playlist playlist = playlistMapper.toEntity(playlistRequest);

        Playlist playlistSalvo = playlistRepository.save(playlist);

        PlaylistResponse playlistResponse = playlistMapper.toResponse(playlistSalvo);

        return playlistResponse;

    }

    public List<PlaylistResponse> listAll() {
        List<Playlist> playlists = playlistRepository.findAll();

        if (playlists.isEmpty()) {
            throw new RuntimeException("nao existe nenhuma Playlist cadastrada");
        } else {
            List<PlaylistResponse> dtos = new ArrayList<>();

            for (Playlist playlist : playlists) {
                dtos.add(playlistMapper.toResponse(playlist));
            }
            return dtos;
        }

    }

    public PlaylistResponse findById(long id) {

        Playlist playlist = playlistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Playlist com esse id"));

        return playlistMapper.toResponse(playlist);
    }

    public PlaylistResponse update(long id, PlaylistRequest playlistRequest) {

        Playlist playlist = playlistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Playlist com esse id"));

        playlist.setNome(playlistRequest.nome());

        Playlist playlistSalvo = playlistRepository.save(playlist);

        return playlistMapper.toResponse(playlistSalvo);

    }

    public void delete(long id) {

        Playlist playlist = playlistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Playlist com esse id"));

        playlistRepository.delete(playlist);

    }

    public PlaylistResponse adicionarMusica(long playlistId, long musicaId) {

        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist não encontrado"));

        Musica musica = musicaRepository.findById(musicaId)
                .orElseThrow(() -> new RuntimeException("Musica não encontrado"));

        playlist.getMusicas().add(musica);
        musica.getPlaylist().add(playlist);

        Playlist playlistSalvo = playlistRepository.save(playlist);

        return playlistMapper.toResponse(playlistSalvo);
    }
}
