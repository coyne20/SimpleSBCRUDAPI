package in.bushansirgur.springbootjdbc.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EmployeeDiffblueTest {
    /**
     * Methods under test:
     *
     * <ul>
     *   <li>{@link Employee#setDepartment(String)}
     *   <li>{@link Employee#setId(Long)}
     *   <li>{@link Employee#setLocation(String)}
     *   <li>{@link Employee#setName(String)}
     *   <li>{@link Employee#getDepartment()}
     *   <li>{@link Employee#getId()}
     *   <li>{@link Employee#getLocation()}
     *   <li>{@link Employee#getName()}
     * </ul>
     */
    @Test
    void testSetDepartment() {
        Employee employee = new Employee("Name", "Location", "Department");
        employee.setDepartment("Department");
        employee.setId(1L);
        employee.setLocation("Location");
        employee.setName("Name");
        String actualDepartment = employee.getDepartment();
        Long actualId = employee.getId();
        String actualLocation = employee.getLocation();
        assertEquals("Department", actualDepartment);
        assertEquals("Location", actualLocation);
        assertEquals("Name", employee.getName());
        assertEquals(1L, actualId.longValue());
    }
}
