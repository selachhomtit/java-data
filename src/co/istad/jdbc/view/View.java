package co.istad.jdbc.view;

import co.istad.jdbc.model.Article;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class View {

    // 📋 MAIN MENU
    public static void printAppMenu() {
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("           ARTICLE MANAGEMENT SYSTEM           ");
        table.addCell(" 1) List Articles                              ");
        table.addCell(" 2) Add Article                               ");
        table.addCell(" 3) Update Article                            ");
        table.addCell(" 4) Delete Article                            ");
        table.addCell(" 0) Exit                                      ");
        print(table.render());
    }

    // 📄 SINGLE ARTICLE
    public static void table(Article article) {
        if (article == null) {
            System.out.println("❌ No article found!");
            return;
        }

        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        header(table);
        addRow(table, article);

        print(table.render());
    }

    // 📄 LIST OF ARTICLES
    public static void table(List<Article> articleList) {
        if (articleList == null || articleList.isEmpty()) {
            System.out.println("❌ No articles available!");
            return;
        }

        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        header(table);
        for (Article article : articleList) {
            addRow(table, article);
        }

        print(table.render());
    }

    // 🔁 TABLE HEADER
    private static void header(Table table) {
        table.addCell("ID");
        table.addCell("TITLE");
        table.addCell("DESCRIPTION");
        table.addCell("AUTHOR");
        table.addCell("PUBLISHED");
        table.addCell("VIEWS");
    }

    // 🔁 TABLE ROW
    private static void addRow(Table table, Article article) {
        table.addCell(String.valueOf(article.getId()));
        table.addCell(article.getTitle());
        table.addCell(article.getDescription());
        table.addCell(article.getAuthor());
        table.addCell(String.valueOf(article.isPublished()));
        table.addCell(String.valueOf(article.getViewCount()));
    }

    // 🖨 PRINT
    private static void print(String text) {
        System.out.println(text);
    }
}
