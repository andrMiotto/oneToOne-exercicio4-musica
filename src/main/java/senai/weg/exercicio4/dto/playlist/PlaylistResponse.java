package senai.weg.exercicio4.dto.playlist;

import java.util.List;

import senai.weg.exercicio4.dto.musica.MusicaResumo;
import senai.weg.exercicio4.model.Musica;

public record PlaylistResponse(

        long id,
        String nome,
        List<MusicaResumo> musicas

) {

}
