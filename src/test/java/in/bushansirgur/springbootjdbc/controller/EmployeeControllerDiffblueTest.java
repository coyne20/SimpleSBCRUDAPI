package in.bushansirgur.springbootjdbc.controller;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bushansirgur.springbootjdbc.DAO.EmployeeDAO;
import in.bushansirgur.springbootjdbc.entity.Employee;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(classes = {EmployeeController.class, Employee.class})
@ExtendWith(SpringExtension.class)
class EmployeeControllerDiffblueTest {
    @Autowired
    private Employee employee;

    @Autowired
    private EmployeeController employeeController;

    @MockBean
    private EmployeeDAO employeeDAO;

    /**
     * Method under test: {@link EmployeeController#findAll()}
     */
    @Test
    void testFindAll() throws Exception {
        when(employeeDAO.findAll()).thenReturn(new ArrayList<>());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/employees");
        MockMvcBuilders.standaloneSetup(employeeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("[]"));
    }

    /**
     * Method under test: {@link EmployeeController#findAll()}
     */
    @Test
    void testFindAll2() throws Exception {
        when(employeeDAO.findAll()).thenReturn(new ArrayList<>());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/employees");
        requestBuilder.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(employeeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("[]"));
    }

    /**
     * Method under test: {@link EmployeeController#findById(int)}
     */
    @Test
    void testFindById() throws Exception {
        when(employeeDAO.findById(anyInt())).thenReturn(new Employee("Name", "Location", "Department"));
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/employees/{id}", 1);
        MockMvcBuilders.standaloneSetup(employeeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content()
                        .string("{\"id\":null,\"name\":\"Name\",\"location\":\"Location\",\"department\":\"Department\"}"));
    }

    /**
     * Method under test: {@link EmployeeController#deleteById(int)}
     */
    @Test
    void testDeleteById() throws Exception {
        when(employeeDAO.deleteById(anyInt())).thenReturn(1);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/employees/{id}", 1);
        MockMvcBuilders.standaloneSetup(employeeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("1 Employee(s) delete from the database"));
    }

    /**
     * Method under test: {@link EmployeeController#deleteById(int)}
     */
    @Test
    void testDeleteById2() throws Exception {
        when(employeeDAO.deleteById(anyInt())).thenReturn(1);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/employees/{id}", 1);
        requestBuilder.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(employeeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("1 Employee(s) delete from the database"));
    }

    /**
     * Method under test: {@link EmployeeController#save(Employee)}
     */
    @Test
    void testSave() throws Exception {
        when(employeeDAO.save(Mockito.<Employee>any())).thenReturn(1);

        Employee employee2 = new Employee();
        employee2.setDepartment("Department");
        employee2.setId(1L);
        employee2.setLocation("Location");
        employee2.setName("Name");
        String content = (new ObjectMapper()).writeValueAsString(employee2);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        MockMvcBuilders.standaloneSetup(employeeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("1 Employee(s) saved successfully"));
    }

    /**
     * Method under test: {@link EmployeeController#update(Employee, int)}
     */
    @Test
    void testUpdate() throws Exception {
        when(employeeDAO.update(Mockito.<Employee>any(), anyInt())).thenReturn(1);

        Employee employee2 = new Employee();
        employee2.setDepartment("Department");
        employee2.setId(1L);
        employee2.setLocation("Location");
        employee2.setName("Name");
        String content = (new ObjectMapper()).writeValueAsString(employee2);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.put("/employees/{id}", 1)
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        MockMvcBuilders.standaloneSetup(employeeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("1 Employee(s) updated successfully"));
    }
}
