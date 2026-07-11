package com.johnblando.quickstart.dao.impl;

import com.johnblando.quickstart.dao.impl.BookDaoImpl;
import com.johnblando.quickstart.domain.Author;
import com.johnblando.quickstart.domain.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class BookDaoImplTests {

  @Mock
  private JdbcTemplate jdbcTemplate;

  @InjectMocks
  private BookDaoImpl underTest;

  @Test
  public void testThatCreateBookGeneratesCorrectSql() {
    Book book = Book.builder()
        .isbn("978-1-2345-6780-0")
        .title("The Shadow in the Attic")
        .authorId(1L)
        .build();

    underTest.create(book);

    verify(jdbcTemplate).update(
        eq("INSERT INTO books (isbn, title, author_id) VALUES (?, ?, ?)"),
        eq("978-1-2345-6780-0"),
        eq("The Shadow in the Attic"),
        eq(1l)
    );
  }

  @Test
  public void testThatFindOneBookGeneratesTheCorrectSql() {
    underTest.find("978-1-2345-6780-0");

    verify(jdbcTemplate).query(
        eq("SELECT isbn, title, author_id FROM books WHERE isbn = ? LIMIT 1"),
        any(RowMapper.class),
        eq("978-1-2345-6780-0")
    );
  }
}
