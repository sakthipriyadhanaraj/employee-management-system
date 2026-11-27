package com.example.demo.controller;

import java.util.Optional;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class EmployeeControllerTest {

    private static final String VALID_EMPLOYEE =
            "{\"name\":\"Ananya\",\"department\":\"Engineering\"}";
    private EmployeeRepository repository;
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        repository = mock(EmployeeRepository.class);
        mvc = MockMvcBuilders.standaloneSetup(
                new EmployeeController(new EmployeeService(repository))).build();
    }

    @Test
    void missingEmployeeReturnsNotFoundForGetUpdateAndDelete() throws Exception {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        mvc.perform(get("/api/employees/99")).andExpect(status().isNotFound());
        mvc.perform(put("/api/employees/99")
                .contentType(MediaType.APPLICATION_JSON).content(VALID_EMPLOYEE))
                .andExpect(status().isNotFound());
        mvc.perform(delete("/api/employees/99")).andExpect(status().isNotFound());
    }

    @Test
    void validCreateReturnsCreated() throws Exception {
        when(repository.save(any(Employee.class))).thenAnswer(call -> call.getArgument(0));
        mvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON).content(VALID_EMPLOYEE))
                .andExpect(status().isCreated());
    }

    @Test
    void invalidCreateReturnsBadRequest() throws Exception {
        mvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"department\":\"Engineering\"}"))
                .andExpect(status().isBadRequest());
        mvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":1,\"name\":\"Ananya\",\"department\":\"Engineering\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void existingEmployeeCanBeDeleted() throws Exception {
        Employee employee = new Employee("Ananya", "Engineering");
        employee.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(employee));

        mvc.perform(delete("/api/employees/1")).andExpect(status().isNoContent());
        verify(repository).delete(employee);
    }
}
