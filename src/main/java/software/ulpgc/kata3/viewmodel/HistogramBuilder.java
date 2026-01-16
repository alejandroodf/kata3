package software.ulpgc.kata3.viewmodel;

import software.ulpgc.kata3.model.Movie;

import java.util.List;
import java.util.function.Function;

public class HistogramBuilder {
    private final Function<Movie, Integer> binarize;

    public HistogramBuilder(Function<Movie, Integer> binarize) {
        this.binarize = binarize;
    }

    public Histogram buildWith(List<Movie> movieList){
        Histogram histograma = new Histogram();
        for(Movie movie : movieList){
            histograma.add(binOf(movie));
        }
        return histograma;
    }

    private int binOf(Movie movie) {
        return binarize.apply(movie);
    }
}
