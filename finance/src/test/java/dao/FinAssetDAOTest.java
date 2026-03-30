package dao;

import domain.FinAsset;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class FinAssetDAOTest {

    @Test
    public void testFindAll() {
        FinAssetDAO dao = new FinAssetDAO();

        List<FinAsset> list = dao.findAll();

        assertNotNull(list);
    }

    @Test
    public void testInsert() {
        FinAssetDAO dao = new FinAssetDAO();

        FinAsset f = new FinAsset(
                1,
                "TEST_REG",
                "2026-01-01",
                "TEST_EMITENT",
                "TEST_FORM",
                1000.0,
                100
        );

        dao.insert(f);

        List<FinAsset> list = dao.findAll();

        boolean found = false;

        for (FinAsset fa : list) {
            if ("TEST_EMITENT".equals(fa.getEmitent())) {
                found = true;
                break;
            }
        }

        assertTrue(found);
    }
}