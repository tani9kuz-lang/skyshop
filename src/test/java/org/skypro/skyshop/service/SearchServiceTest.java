package org.skypro.skyshop.service;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.SearchResult;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SearchServiceTest {
    @Mock
    private StorageService storageServiceMock;
    @InjectMocks
    private SearchService searchService;



    //Поиск в случае отсутствия объектов в StorageService
    @Test
    void shouldReturnEmptyListWhenStorageIsEmpty() {
        when(storageServiceMock.getAllSearchables()).thenReturn(Collections.emptyList());
        Collection<SearchResult> result = searchService.search("Планшет");
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }

    //Поиск в случае, если объекты в StorageService есть, но нет подходящего
    @Test

    void shouldReturnEmptyListWhenNoObjectsMatchSearchTerm() {

        Searchable product = new SimpleProduct("Планшет", 25000);
        Searchable article = new Article("Как выбрать наушники", "Lorem ipsum...");

        when(storageServiceMock.getAllSearchables()).thenReturn(List.of(product, article));

        Collection<SearchResult> result = searchService.search("iPhone");

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }


    // Поиск, когда есть подходящий объект в StorageService
    @Test
    void shouldReturnCorrectSearchResultWhenMatchExists() {
        Searchable product = new SimpleProduct("Планшет Apple iPad", 60000);
        Searchable article = new Article("Обзор на Планшет 2026", "Текст статьи...");

        when(storageServiceMock.getAllSearchables()).thenReturn(List.of(product, article));

        Collection<SearchResult> result = searchService.search("Планшет");

        assertNotNull(result);
        assertEquals(2, result.size());

        List<SearchResult> resultList = List.copyOf(result);

        assertEquals(product.getId().toString(), resultList.get(0).getId());
        assertEquals("Планшет Apple iPad", resultList.get(0).getName());

        assertEquals(article.getId().toString(), resultList.get(1).getId());
        assertEquals("Обзор на Планшет 2026", resultList.get(1).getName());
    }

}
