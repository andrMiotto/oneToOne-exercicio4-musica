package senai.weg.exercicio4.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio4.dto.musica.MusicaRequest;
import senai.weg.exercicio4.dto.musica.MusicaResponse;
import senai.weg.exercicio4.dto.musica.MusicaResumo;
import senai.weg.exercicio4.dto.playlist.PlaylistResumo;
import senai.weg.exercicio4.model.Musica;

@Component
@RequiredArgsConstructor
public class MusicaMapper {

    private final PlaylistMapper playlistMapper;

    public Musica toEntity(MusicaRequest musicaRequest) {

        return new Musica(musicaRequest.nome(), musicaRequest.artista());

    }

    public MusicaResponse toResponse(Musica musica) {

        List<PlaylistResumo> playlists = musica.getPlaylist().stream()
                .map(playlistMapper::toPlaylistResumo)
                .toList();

        return new MusicaResponse(musica.getId(), musica.getNome(), musica.getArtista(), playlists);
    }

    public MusicaResumo toMusicaResumo(Musica musica) {
        return new MusicaResumo(musica.getId(), musica.getNome(), musica.getArtista());
    }

}
