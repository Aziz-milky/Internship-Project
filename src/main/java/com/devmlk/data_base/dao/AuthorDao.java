package com.devmlk.data_base.dao;

import com.devmlk.data_base.domain.Author;

import java.util.Optional;
import java.util.List;
public interface AuthorDao {

    void create(Author author);

    Optional<Author> findOne(long l);

    List<Author> find();

    void update(long id ,Author author);

    void delete(long id);
}
