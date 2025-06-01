package learn.foraging.data;

import learn.foraging.models.Forager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ForagerFileRepositoryTest {

    static final String SEED_PATH = "./data/foragers-seed.csv";
    static final String TEST_PATH = "./data/foragers-test.csv";
    static final int LAST_INDEX = 3;

    ForagerFileRepository repository = new ForagerFileRepository(TEST_PATH);

    @BeforeEach
    void setup() throws IOException {
        Path seedPath = Paths.get(SEED_PATH);
        Path testPath = Paths.get(TEST_PATH);
        Files.copy(seedPath, testPath, StandardCopyOption.REPLACE_EXISTING);
    }

    @Test
    void shouldNotAddNull() throws DataException {
        assertNull(repository.add(null));
    }

    @Test
    void shouldAdd() throws DataException{
        Forager forager = new Forager();
        forager.setFirstName("Test 1");
        forager.setLastName("Test, 1");
        forager.setState("CT");
        assertNotNull(repository.add(forager));
        List<Forager> foragers = repository.findAll();
        Forager actual = foragers.get(LAST_INDEX+1);
        assertEquals(forager.getFirstName(), actual.getFirstName());
        assertEquals(forager.getLastName(), actual.getLastName());
        assertEquals(forager.getState(), actual.getState());
    }

    @Test
    void shouldFindAll() {
        ForagerFileRepository repo = new ForagerFileRepository("./data/foragers.csv");
        List<Forager> all = repo.findAll();
        assertEquals(1001, all.size());
    }
}