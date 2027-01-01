import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class TinyVMTest {
    @Test
    void multipliesBeforeAdding() {
        byte[] code = {0x1a, 0x1b, 0x1c, 0x68, 0x60, (byte) 0xac};
        assertEquals(14, TinyVM.run(code, new int[]{2, 3, 4}));
    }
}