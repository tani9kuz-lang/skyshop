package org.skypro.skyshop.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

public class SearchResult {
    private final String id;
    private final String name;

    @JsonIgnore
    private final String contentType;


    public SearchResult(String id, String name, String contentType) {
        this.id = id;
        this.name = name;
        this.contentType = contentType;
    }


    public static SearchResult fromSearchable(Searchable searchable) {
        if (searchable == null) {
            return null;
        }
        String stringId = searchable.getId().toString();
        String name = searchable.searchTerm();
        String contentType = searchable.getOfTypeContent();

        return new SearchResult(stringId, name, contentType);
    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    @JsonIgnore
    public String getContentType() {
        return contentType;
    }
}
