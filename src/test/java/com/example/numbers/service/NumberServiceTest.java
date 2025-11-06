package com.example.numbers.service;

import com.example.numbers.entity.NumberEntry;
import com.example.numbers.repo.NumberRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class NumberServiceTest {

    @Test
    @DisplayName("addAndListSorted сохраняет число и возвращает отсортированный список")
    void addAndListSorted_savesAndReturnsSorted() {
        NumberRepository repo = mock(NumberRepository.class);
        when(repo.findAllValuesSortedAsc()).thenReturn(List.of(1L, 2L, 3L));

        NumberService service = new NumberService(repo);
        List<Long> result = service.addAndListSorted(2L);

        ArgumentCaptor<NumberEntry> captor = ArgumentCaptor.forClass(NumberEntry.class);
        verify(repo).save(captor.capture());
        assertThat(captor.getValue().getValue()).isEqualTo(2L);

        assertThat(result).containsExactly(1L, 2L, 3L);

        InOrder inOrder = inOrder(repo);
        inOrder.verify(repo).save(any(NumberEntry.class));
        inOrder.verify(repo).findAllValuesSortedAsc();
        inOrder.verifyNoMoreInteractions();
    }

    @Test
    @DisplayName("Поддерживаются дубликаты значений")
    void addAndListSorted_allowsDuplicates() {
        NumberRepository repo = mock(NumberRepository.class);
        when(repo.findAllValuesSortedAsc()).thenReturn(List.of(2L, 2L, 3L));

        NumberService service = new NumberService(repo);
        List<Long> result = service.addAndListSorted(2L);

        assertThat(result).containsExactly(2L, 2L, 3L);
        verify(repo).save(any(NumberEntry.class));
        verify(repo).findAllValuesSortedAsc();
    }

    @Test
    @DisplayName("Поддерживаются отрицательные числа")
    void addAndListSorted_handlesNegative() {
        NumberRepository repo = mock(NumberRepository.class);
        when(repo.findAllValuesSortedAsc()).thenReturn(List.of(-5L, 0L, 7L));

        NumberService service = new NumberService(repo);
        List<Long> result = service.addAndListSorted(-5L);

        assertThat(result).containsExactly(-5L, 0L, 7L);
        verify(repo).save(any(NumberEntry.class));
    }

    @Test
    @DisplayName("Пустой список допустим (если репозиторий так вернул)")
    void addAndListSorted_handlesEmptyReturn() {
        NumberRepository repo = mock(NumberRepository.class);
        when(repo.findAllValuesSortedAsc()).thenReturn(List.of());

        NumberService service = new NumberService(repo);
        List<Long> result = service.addAndListSorted(42L);

        assertThat(result).isEmpty();
        verify(repo).save(any(NumberEntry.class));
    }

    @Test
    @DisplayName("Исключение из репозитория пробрасывается наверх")
    void addAndListSorted_propagatesRepositoryException() {
        NumberRepository repo = mock(NumberRepository.class);
        when(repo.findAllValuesSortedAsc()).thenThrow(new RuntimeException("DB error"));

        NumberService service = new NumberService(repo);

        assertThatThrownBy(() -> service.addAndListSorted(1L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("DB error");

        verify(repo).save(any(NumberEntry.class));
        verify(repo).findAllValuesSortedAsc();
    }
}