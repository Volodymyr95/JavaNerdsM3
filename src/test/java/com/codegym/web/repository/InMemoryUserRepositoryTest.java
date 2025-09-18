package com.codegym.web.repository;

import com.codegym.web.model.User;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryUserRepositoryTest {

    @Test
    void saveAndFindById_returnsUser() {
        InMemoryUserRepository repo = new InMemoryUserRepository();
        User user = new User();

        repo.save(user);
        Optional<User> result = repo.findById(user.getId());

        assertTrue(result.isPresent());
        assertEquals(user, result.get());
    }

    @Test
    void saveAndFindAll_returnsAllUsers() {
        InMemoryUserRepository repo = new InMemoryUserRepository();
        User user1 = new User();
        User user2 = new User();
        User user3 = new User();

        repo.save(user1);
        repo.save(user2);
        repo.save(user3);

        List<User> users = repo.findAll();
        assertEquals(3, users.size());
    }

    @Test
    void findById_returnsNullIfNotFound() {
        InMemoryUserRepository repo = new InMemoryUserRepository();

        Optional<User> result = repo.findById(1L);
        assertFalse(result.isPresent());
    }

    @Test
    void findAll_returnsEmptyListIfNotFound() {
        InMemoryUserRepository repo = new InMemoryUserRepository();

        List<User> user = repo.findAll();
        assertTrue(user.isEmpty());
    }

    @Test
    void delete_returnsTrueIfUserDeleted() {
        InMemoryUserRepository repo = new InMemoryUserRepository();

        User user = new User();
        repo.save(user);

        assertTrue(repo.delete(user.getId()));
    }

    @Test
    void delete_returnsFalseIfUserNotDeleted() {
        InMemoryUserRepository repo = new InMemoryUserRepository();

        assertFalse(repo.delete(15L));
    }

    @Test
    void update_returnsTrueIfUserUpdated() {
        InMemoryUserRepository repo = new InMemoryUserRepository();

        int initialAge = 29;
        int updatedAge = 200;

        User user = new User();
        user.setAge(initialAge);

        repo.save(user);

        User updatedUser = new User();
        updatedUser.setId(user.getId());
        updatedUser.setAge(updatedAge);

        repo.update(updatedUser);

        Optional<User> result = repo.findById(user.getId());

        assertTrue(result.isPresent());
        assertEquals(updatedAge, result.get().getAge());
    }

    @Test
    void update_returnsFalseIfUserIdIsNull() {
        InMemoryUserRepository repo = new InMemoryUserRepository();

        String name = "John";
        String lastName = "Doe";
        String email = "john@doe.com";
        int age = 29;
        User user = new User(name, lastName, email, age);

        assertFalse(repo.update(user));
    }

    @Test
    void update_returnsFalseIfNoSuchUserID() {
        InMemoryUserRepository repo = new InMemoryUserRepository();

        Long id = 13L;
        String name = "John";
        String lastName = "Doe";
        String email = "john@doe.com";
        int age = 29;
        User user = new User(id, name, lastName, email, age);

        assertFalse(repo.update(user));
    }
}