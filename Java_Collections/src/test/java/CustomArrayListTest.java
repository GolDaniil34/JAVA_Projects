import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class CustomArrayListTest {

    @Test
    public void testList() {
        CustomArrayList<Object> list = new CustomArrayList<>();
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
        Object obj = new Object();
        list.add(obj);
        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
        assertEquals(obj, list.get(0));
    }

    @Test
    public void testExceptions() {
        CustomArrayList<Object> list = new CustomArrayList<>();
        assertThrows(NullPointerException.class, () -> {list.add(null);});
        assertThrows(IndexOutOfBoundsException.class, () -> {list.get(-1);});
        list.add(new Object());
        assertThrows(IndexOutOfBoundsException.class, () -> {list.get(list.size());});
        assertThrows(IndexOutOfBoundsException.class, () -> {list.remove(list.size());});
    }

    @Test
    public void testRemove() {
        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        String res = list.remove(1);
        assertEquals("B", res);
        assertEquals(2, list.size());
        assertEquals("A",  list.get(0));
        assertEquals("C", list.get(1));
        res = list.remove(1);
        assertEquals("C", res);
        assertEquals(1, list.size());
    }

    @Test
    public void testIterator() {
        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        StringBuilder sb = new StringBuilder();
        for (String s : list) {
            sb.append(s);
        }
        assertEquals("ABC", sb.toString());
        Iterator<String> iterator = list.iterator();
        for (int i = 0; i < list.size(); i++) {
            iterator.next();
        }
        assertThrows(NoSuchElementException.class, () -> {iterator.next();});
    }

    @Test
    public void testCapacity() {
        CustomArrayList<Integer> list = new CustomArrayList<>();
        for (int i = 0; i < 16; i++) {
            list.add(i);
        }
        assertEquals(16, list.size());
        for (int i = 0; i < 16; i++) {
            assertEquals(i, list.get(i));
        }
    }
}
