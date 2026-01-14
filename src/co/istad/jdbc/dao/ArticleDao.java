package co.istad.jdbc.dao;

import co.istad.jdbc.model.Article;
import java.util.List;


public interface ArticleDao {

    List<Article> findAll();

    Article findById(int id);

    void insert(Article article);

    void update(Article article);

    void delete(int id);

    List<Article> findWithPagination(int limit, int offset);
}
