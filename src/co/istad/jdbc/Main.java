package co.istad.jdbc;

import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.dao.ArticleDaoImpl;
import co.istad.jdbc.model.Article;
import co.istad.jdbc.util.InputUtil;
import co.istad.jdbc.view.View;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Initialize database connection
        DbConfig.init();

        ArticleDaoImpl articleDao = new ArticleDaoImpl();

        do {
            View.printAppMenu();
            int menu = InputUtil.readInt("Enter your option: ");

            switch (menu) {
                case 1 -> {
                    System.out.println("List Articles");
                    List<Article> articleList = articleDao.findAll();
                    if (articleList.isEmpty()) {
                        System.out.println("❌ No articles found.");
                    } else {
                        View.table(articleList);
                    }
                }
                case 2 -> System.out.println("Add Article");
                case 3 -> System.out.println("Update Article");
                case 4 -> System.out.println("Delete Article");
                case 0 -> System.exit(0);
                default -> System.out.println("Invalid option");
            }
        } while (true);
    }
}
