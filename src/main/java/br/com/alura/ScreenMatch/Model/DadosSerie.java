package br.com.alura.ScreenMatch.Model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosSerie(@JsonAlias("Title") String titulo, @JsonAlias("totalSeasons") Integer toralTemporadas, @JsonAlias("imdbRating") String avaliacao) {

}
