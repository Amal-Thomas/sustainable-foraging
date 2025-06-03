package learn.foraging.domain;

import learn.foraging.data.DataException;
import learn.foraging.data.ForageRepositoryDouble;
import learn.foraging.data.ForagerRepositoryDouble;
import learn.foraging.data.ItemRepositoryDouble;
import learn.foraging.models.Category;
import learn.foraging.models.Forage;
import learn.foraging.models.Forager;
import learn.foraging.models.Item;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class ForageServiceTest {

    ForageService service = new ForageService(
            new ForageRepositoryDouble(),
            new ForagerRepositoryDouble(),
            new ItemRepositoryDouble());

    @Test
    void shouldAdd() throws DataException {
        Forage forage = new Forage();
        forage.setDate(LocalDate.now());
        forage.setForager(ForagerRepositoryDouble.FORAGER);
        forage.setItem(ItemRepositoryDouble.ITEM);
        forage.setKilograms(0.5);

        Result<Forage> result = service.add(forage);
        assertTrue(result.isSuccess());
        assertNotNull(result.getPayload());
        assertEquals(36, result.getPayload().getId().length());
    }

    @Test
    void shouldNotAddWhenForagerNotFound() throws DataException {

        Forager forager = new Forager();
        forager.setId("30816379-188d-4552-913f-9a48405e8c08");
        forager.setFirstName("Ermengarde");
        forager.setLastName("Sansom");
        forager.setState("NM");

        Forage forage = new Forage();
        forage.setDate(LocalDate.now());
        forage.setForager(forager);
        forage.setItem(ItemRepositoryDouble.ITEM);
        forage.setKilograms(0.5);

        Result<Forage> result = service.add(forage);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddWhenItemNotFound() throws DataException {

        Item item = new Item(11, "Dandelion", Category.EDIBLE, new BigDecimal("0.05"));

        Forage forage = new Forage();
        forage.setDate(LocalDate.now());
        forage.setForager(ForagerRepositoryDouble.FORAGER);
        forage.setItem(item);
        forage.setKilograms(0.5);

        Result<Forage> result = service.add(forage);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldNotAddDuplicate() throws DataException {
        Forage forage = new Forage();
        forage.setDate(LocalDate.of(2020, 6, 26));
        forage.setForager(ForagerRepositoryDouble.FORAGER);
        forage.setItem(ItemRepositoryDouble.ITEM);
        forage.setKilograms(1.6);
        Result<Forage> result = service.add(forage);
        assertFalse(result.isSuccess());
    }

    @Test
    void shouldGetReportKgPerItem() throws DataException {
        Map<Item, Double> actual = service.reportKgPerItem(LocalDate.of(2020, 6, 26));
        Map<Item, Double> expected = Map.of(ItemRepositoryDouble.ITEM, ForageRepositoryDouble.FORAGE.getKilograms());
        assertEquals(expected, actual);
    }

    @Test
    void shouldGetReportCategoryValue() throws DataException {
        HashMap<Category, BigDecimal> actual = service.reportCategoryValue(LocalDate.of(2020, 6, 26));
        HashMap<Category, BigDecimal> expected = new HashMap<>();
        expected.put(ItemRepositoryDouble.ITEM.getCategory(),
                ItemRepositoryDouble.ITEM.getDollarPerKilogram().multiply(
                        new BigDecimal(ForageRepositoryDouble.FORAGE.getKilograms())));
        assertEquals(expected, actual);
    }

    @Test
    void shouldFindByDate() throws DataException {
        List<Forage> actual = service.findByDate(LocalDate.of(2020, 6, 26));
        List<Forage> expected = List.of(ForageRepositoryDouble.FORAGE);
        assertEquals(expected, actual);
    }
}