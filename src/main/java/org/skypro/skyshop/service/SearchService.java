package org.skypro.skyshop.service;

import org.skypro.skyshop.model.SearchResult;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    public Collection<SearchResult> search(String searchInput) {
        return storageService.getAllSearchables().stream()

                .filter(element -> element != null
                        && searchInput != null
                        && !searchInput.isBlank()
                        && element.searchTerm().toLowerCase().contains(searchInput.toLowerCase()))

                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}