package co.istad.jdbc.dao;

import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.model.Article;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArticleDaoImpl implements ArticleDao {

    private final Connection conn;

    public ArticleDaoImpl() {
        conn = DbConfig.getConn();
    }

    @Override
    public List<Article> findAll() {
        List<Article> articleList = new ArrayList<>();

        String sql = "SELECT * FROM articles";

        try (
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {
            while (rs.next()) {
                Article article = new Article();
                article.setId(rs.getInt("id"));
                article.setTitle(rs.getString("title"));
                article.setDescription(rs.getString("description"));
                article.setAuthor(rs.getString("author"));

                // ✅ FIXED COLUMN NAME
                article.setPublished(rs.getBoolean("is_published"));

                article.setViewCount(rs.getInt("view_count"));
                articleList.add(article);
            }
        } catch (SQLException e) {
            System.out.println("❌ SQL error: " + e.getMessage());
        }

        return articleList;
    }

    @Override
    public Article findById(int id) {
        return null;
    }

    @Override
    public void insert(Article article) {

    }

    @Override
    public void update(Article article) {

    }

    @Override
    public void delete(int id) {

    }

    @Override
    public List<Article> findWithPagination(int limit, int offset) {
        return List.of();
    }
}
