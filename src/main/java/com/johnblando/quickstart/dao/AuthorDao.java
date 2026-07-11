package com.johnblando.quickstart.dao;

import com.johnblando.quickstart.domain.Author;

import java.util.Optional;

public interface AuthorDao {
  void create(Author author);

  Optional<Author> findOne(long l);
}
