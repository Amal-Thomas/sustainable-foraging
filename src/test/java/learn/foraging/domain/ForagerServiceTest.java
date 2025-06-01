package learn.foraging.domain;

import learn.foraging.data.DataException;
import learn.foraging.data.ForagerRepositoryDouble;
import learn.foraging.models.Forager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ForagerServiceTest {

    ForagerService service = new ForagerService(new ForagerRepositoryDouble());

    @Test
    void shouldNotAddNull() throws DataException {
        Result<Forager> result = service.add(null);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddDuplicateForager() throws DataException {
        Forager forager = new Forager();
        forager.setFirstName("Jilly");
        forager.setLastName("Sisse");
        forager.setState("GA");
        Result<Forager> result = service.add(forager);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddNullFirstName() throws DataException {
        Forager forager = new Forager();
        forager.setFirstName(null);
        forager.setLastName("Test, 1");
        forager.setState("CT");
        Result<Forager> result = service.add(forager);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddBlankFirstName() throws DataException {
        Forager forager = new Forager();
        forager.setFirstName("");
        forager.setLastName("Test, 1");
        forager.setState("CT");
        Result<Forager> result = service.add(forager);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddNullLastName() throws DataException {
        Forager forager = new Forager();
        forager.setFirstName("test 1");
        forager.setLastName(null);
        forager.setState("CT");
        Result<Forager> result = service.add(forager);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddBlankLastName() throws DataException {
        Forager forager = new Forager();
        forager.setFirstName("test 1");
        forager.setLastName(" ");
        forager.setState("CT");
        Result<Forager> result = service.add(forager);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddNullStateName() throws DataException {
        Forager forager = new Forager();
        forager.setFirstName("test 1");
        forager.setLastName("test, 1");
        forager.setState(null);
        Result<Forager> result = service.add(forager);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddBlankStateName() throws DataException {
        Forager forager = new Forager();
        forager.setFirstName("test 1");
        forager.setLastName("test, 1");
        forager.setState("     ");
        Result<Forager> result = service.add(forager);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldAdd() throws DataException{
        Forager forager = new Forager();
        forager.setFirstName("test 1");
        forager.setLastName("test, 1");
        forager.setState("CT");
        Result<Forager> result = service.add(forager);
        assertTrue(result.isSuccess());
    }
}