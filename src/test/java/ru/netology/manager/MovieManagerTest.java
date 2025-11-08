package ru.netology.manager;

import org.junit.jupiter.api.Test;
import ru.netology.domain.Movie;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class MovieManagerTest {
    MovieManager manager;
    Movie first;
    Movie second;
    Movie third;
    Movie fourth;
    Movie fifth;
    Movie sixth;
    Movie seventh;
    Movie eighth;
    Movie ninth;
    Movie tenth;
    Movie eleventh;
    Movie twelfth;

    @BeforeEach
    public void setUp() {
        manager = new MovieManager();
        first = new Movie();
        second = new Movie();
        third = new Movie();
        manager.add(first);
        manager.add(second);
        manager.add(third);
    }

    @Test
    void shouldAddMovie() {
        manager.add(fourth);
        int expected = 4;
        int actual = manager.getLastMovies().length;

        assertEquals(expected, actual);
    }
    
    @Test
    void shouldReturnLastLimitMoviesWhenMoreThanLimit() {
        MovieManager managerWithLimit = new MovieManager(5);
        first = new Movie();
        second = new Movie();
        third = new Movie();
        fourth = new Movie();
        fifth = new Movie();
        sixth = new Movie();
        seventh = new Movie();

        managerWithLimit.add(first);
        managerWithLimit.add(second);
        managerWithLimit.add(third);
        managerWithLimit.add(fourth);
        managerWithLimit.add(fifth);
        managerWithLimit.add(sixth);
        managerWithLimit.add(seventh);

        int expected = 5;
        int actual = managerWithLimit.getLastMovies().length;

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnAllMoviesWhenLessThanLimit() {
        fourth = new Movie();
        fifth = new Movie();
        sixth = new Movie();
        seventh = new Movie();
       
        manager.add(fourth);
        manager.add(fifth);
        manager.add(sixth);
        manager.add(seventh);

        int expected = 7;
        int actual = manager.getLastMovies().length;

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnEmptyArrayWhenNoMovies() {
        MovieManager emptyManager = new MovieManager();

        int expected = 0;
        int actual = emptyManager.getLastMovies().length;

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnMoviesInReverseOrder() {
        Movie[] expected = {third, second, first};
        Movie[] actual = manager.getLastMovies();
    
        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldUseDefaultLimitWhenCreatedWithoutParam() {
        fourth = new Movie();
        fifth = new Movie();
        sixth = new Movie();
        seventh = new Movie();
        eighth = new Movie();
        ninth = new Movie();
        tenth = new Movie();
        eleventh = new Movie();
        twelfth = new Movie();

        manager.add(fourth);
        manager.add(fifth);
        manager.add(sixth);
        manager.add(seventh);
        manager.add(eighth);
        manager.add(ninth);
        manager.add(tenth);
        manager.add(eleventh);
        manager.add(twelfth);

        int expected = 10;
        int actual = manager.getLastMovies().length;

        assertEquals(expected, actual);
    }    
}
