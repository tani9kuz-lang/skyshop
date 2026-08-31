package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

public class Article implements Searchable {

    private final String titleArticle;
    private final String textArticle;
    private final UUID id;

    public Article(String titleArticle, String textArticle) {
        this.titleArticle = titleArticle;
        this.textArticle = textArticle;
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }



    @Override
    public String toString() {
        return titleArticle + " " + textArticle;
    }

    @Override
    public String searchTerm() {
        return toString();
    }

    @Override
    @JsonIgnore
    public String getOfTypeContent() {
        return "ARTICLE";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return java.util.Objects.equals(titleArticle, article.titleArticle);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(titleArticle);
    }


}
