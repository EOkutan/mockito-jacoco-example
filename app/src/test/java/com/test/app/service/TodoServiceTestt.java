package com.test.app.service;

import com.test.app.model.Todo;
import com.test.app.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TodoServiceTestt {
    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoService todoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateTodo() {

    }

    @Test
    void testGetAllTodos() {

    }

    @Test
    void testGetTodoById() {

    }

    @Test
    void testUpdateTodo() {

    }

    @Test
    void testDeleteTodo() {

    }

    @Test
    void testGetTodoById_NotFound() {

    }

    @Test
    void testUpdateTodo_NotFound() {

    }

    @Test
    void testDeleteTodo_NotFound() {

    }

    @Test
    void testGetTodoById_NotFound_ShouldFail() {

    }

    @Test
    void testUpdateTodo_NotFound_ShouldFail() {

    }

    @Test
    void testDeleteTodo_NotFound_ShouldFail() {

    }

    @Test
    void testCreateTodoWithNullTitle_ShouldFail() {

    }
}
