package senai.weg.exercicio4.dto.musica;

import java.util.List;

import senai.weg.exercicio4.dto.playlist.PlaylistResumo;
import senai.weg.exercicio4.model.Playlist;

public record MusicaResponse(

        long id,
        String nome,
        String artista,
        List<PlaylistResumo> playlists

) {

}
