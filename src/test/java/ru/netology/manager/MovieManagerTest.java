package ru.netology.manager;

import ru.netology.domain.Movie;
import ru.netology.repository.MovieRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MovieManagerTest {

    @Mock
    private MovieRepository repository;

    @InjectMocks
    private MovieManager manager;

    @Test
    void shouldCallRepositorySave() {
        // Подготавливаем тестовые данные
        Movie movie = new Movie();

        // Действие: вызываем метод менеджера
        manager.add(movie);

        // Проверка: метод save() у репозитория был вызван ровно один раз с тем же объектом
        verify(repository).save(movie);
    }

    @Test
    void shouldReturnMoviesInReverseOrder() {
        Movie movie1 = new Movie();
        Movie movie2 = new Movie();
        Movie movie3 = new Movie();

        Movie[] returnedByRepository = { movie1, movie2, movie3 };
        Movie[] expected = { movie3, movie2, movie1 };

        // Настраиваем мок: если вызовут repository.findAll(),
        // он должен вернуть массив returnedByRepository
        when(repository.findAll()).thenReturn(returnedByRepository);

        // Действие: вызываем метод менеджера
        Movie[] actual = manager.getAll();

        // Проверяем, что результат — перевёрнутый массив
        assertArrayEquals(expected, actual);

        // Дополнительно проверяем, что менеджер действительно обратился к репозиторию
        verify(repository).findAll();
    }

    @Test
    void shouldCallRemoveById() {
        int id = 1;

        manager.removeById(id);

        verify(repository).removeById(id);
    }    
}
