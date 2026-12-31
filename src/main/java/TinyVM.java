public class TinyVM {
    static int run(byte[] code, int[] locals) {
        int[] stack = new int[10];
        int sp = 0;
        int pc = 0;

        while (true) {
            int opcode = code[pc++] & 0xFF;
            switch (opcode) {
                case 0x1a -> stack[sp++] = locals[0];   // iload_0
                case 0x1b -> stack[sp++] = locals[1];   // iload_1
                case 0x1c -> stack[sp++] = locals[2];   // iload_2
                case 0x68 -> { int b = stack[--sp], a = stack[--sp]; stack[sp++] = a * b; } // imul
                case 0x60 -> { int b = stack[--sp], a = stack[--sp]; stack[sp++] = a + b; } // iadd
                case 0xac -> { return stack[--sp]; }    // ireturn
                default -> throw new IllegalStateException("Unknown opcode " + opcode);
            }
        }
    }

    public static void main(String[] args) {
        byte[] code = {0x1a, 0x1b, 0x1c, 0x68, 0x60, (byte) 0xac};
        System.out.println(run(code, new int[]{2, 3, 4}));
    }
}