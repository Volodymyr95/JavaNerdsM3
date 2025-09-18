package com.codegym.web.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.codegym.web.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InMemoryUserRepository {
  Logger logger = LoggerFactory.getLogger(InMemoryUserRepository.class);

  private final Map<Long, User> db = new HashMap<>();
  private static Long idsCounter = 0L;

  public List<User> findAll() {
    logger.debug("Getting {} users from db", db.size());
    return new ArrayList<>(db.values());
  }

  public Optional<User> findById(Long id) {
    logger.debug("Getting user with id {} from db", id);
    return Optional.ofNullable(db.get(id));
  }

  public User save(User user) {
    long id = ++idsCounter;
    user.setId(id);
    db.put(id, user);
    logger.debug("Saving user with id {} to db", id);
    return user;
  }

  public boolean delete(Long id) {
    logger.debug("Deleting user with id {} from db", id);
    return db.remove(id) != null;
  }

  public boolean update(User user) {
    Long id = user.getId();
    if (id == null || !db.containsKey(id)) {
      return false;
    }
    db.put(id, user);
    logger.debug("Updating user with id {} to db", id);
    return true;
  }

  public static Long getIdsCounter() {
    return ++idsCounter;
  }
}
