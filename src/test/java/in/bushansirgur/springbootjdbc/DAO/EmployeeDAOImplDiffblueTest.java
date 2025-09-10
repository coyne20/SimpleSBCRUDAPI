package in.bushansirgur.springbootjdbc.DAO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import in.bushansirgur.springbootjdbc.entity.Employee;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {EmployeeDAOImpl.class, Employee.class})
@ExtendWith(SpringExtension.class)
class EmployeeDAOImplDiffblueTest {
    @Autowired
    private Employee employee;

    @Autowired
    private EmployeeDAOImpl employeeDAOImpl;

    @MockBean
    private JdbcTemplate jdbcTemplate;

    /**
     * Method under test: {@link EmployeeDAOImpl#findAll()}
     */
    @Test
    void testFindAll() throws DataAccessException {
        ArrayList<Object> objectList = new ArrayList<>();
        when(jdbcTemplate.query(Mockito.<String>any(), Mockito.<RowMapper<Object>>any())).thenReturn(objectList);
        List<Employee> actualFindAllResult = employeeDAOImpl.findAll();
        verify(jdbcTemplate).query(Mockito.<String>any(), Mockito.<RowMapper<Object>>any());
        assertTrue(actualFindAllResult.isEmpty());
        assertSame(objectList, actualFindAllResult);
    }

    /**
     * Method under test: {@link EmployeeDAOImpl#findById(int)}
     */
    @Test
    void testFindById() throws DataAccessException {
        Employee employee = new Employee();
        when(jdbcTemplate.queryForObject(Mockito.<String>any(), Mockito.<RowMapper<Object>>any(), (Object[]) any()))
                .thenReturn(employee);
        Employee actualFindByIdResult = employeeDAOImpl.findById(1);
        verify(jdbcTemplate).queryForObject(Mockito.<String>any(), Mockito.<RowMapper<Object>>any(), (Object[]) any());
        assertSame(employee, actualFindByIdResult);
    }

    /**
     * Method under test: {@link EmployeeDAOImpl#deleteById(int)}
     */
    @Test
    void testDeleteById() throws DataAccessException {
        when(jdbcTemplate.update(Mockito.<String>any(), (Object[]) any())).thenReturn(1);
        int actualDeleteByIdResult = employeeDAOImpl.deleteById(1);
        verify(jdbcTemplate).update(Mockito.<String>any(), (Object[]) any());
        assertEquals(1, actualDeleteByIdResult);
    }

    /**
     * Method under test: {@link EmployeeDAOImpl#save(Employee)}
     */
    @Test
    void testSave() throws DataAccessException {
        when(jdbcTemplate.update(Mockito.<String>any(), (Object[]) any())).thenReturn(1);
        int actualSaveResult = employeeDAOImpl.save(employee);
        verify(jdbcTemplate).update(Mockito.<String>any(), (Object[]) any());
        assertEquals(1, actualSaveResult);
    }

    /**
     * Method under test: {@link EmployeeDAOImpl#update(Employee, int)}
     */
    @Test
    void testUpdate() throws DataAccessException {
        when(jdbcTemplate.update(Mockito.<String>any(), (Object[]) any())).thenReturn(1);
        int actualUpdateResult = employeeDAOImpl.update(employee, 1);
        verify(jdbcTemplate).update(Mockito.<String>any(), (Object[]) any());
        assertEquals(1, actualUpdateResult);
    }
}
