package senai.weg.exercicio4.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio4.dto.musica.MusicaResponse;
import senai.weg.exercicio4.dto.musica.MusicaResumo;
import senai.weg.exercicio4.dto.playlist.PlaylistRequest;
import senai.weg.exercicio4.dto.playlist.PlaylistResponse;
import senai.weg.exercicio4.dto.playlist.PlaylistResumo;
import senai.weg.exercicio4.model.Musica;
import senai.weg.exercicio4.model.Playlist;

@Component
@RequiredArgsConstructor
public class PlaylistMapper {

    private final MusicaMapper musicaMapper;

    public Playlist toEntity(PlaylistRequest playlistRequest) {

        return new Playlist(playlistRequest.nome());
    }

    public PlaylistResponse toResponse(Playlist playlist) {

        List<MusicaResumo> musicas = playlist.getMusicas().stream()
                .map(musicaMapper::toMusicaResumo)
                .toList();

        return new PlaylistResponse(playlist.getId(), playlist.getNome(), musicas);
    }

    public PlaylistResumo toPlaylistResumo(Playlist playlist) {
        return new PlaylistResumo(playlist.getId(), playlist.getNome());
    }

}
