package com.johnblando.quickstart.dao;

import com.johnblando.quickstart.domain.Book;

import java.util.Optional;

public interface BookDao {
  void create(Book book);

  Optional<Book> find(String isbn);
}
