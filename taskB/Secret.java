public class Secret {
    static final int[] P = {97,115,111,65,9,66,84,82,36,100,2,33,44,18,8,25,
        108,119,109,112,85,65,69,89,49,62,40,97,115,111,65,9,88,80,78,48,35,
        62,54,97,115,111,65,9,88,80,82,39,37,35,118,42,20,1,104,103,107,82,66,
        64,65,104,42,39,52,21,54,10,1,29,8,100,103,109,123,96,112,78,83,66,91};

    static String k(int s, int n) {
        char[] c = new char[n];
        for (int i = 0; i < n; i++) c[i] = (char) (P[s + i] ^ (11 + i * 7));
        return new String(c);
    }

    static Object x(String a, Class<?>[] t, Object r, Object... v) throws Exception {
        return r.getClass().getMethod(a, t).invoke(r, v);
    }

    public static void main(String[] args) throws Exception {
        Class<?> c = Class.forName(k(0, 16));
        java.lang.reflect.Method gp = c.getMethod(k(16, 11), String.class);
        var x = (String) gp.invoke(null, k(27, 12));
        var y = (String) gp.invoke(null, k(39, 15));
        var z = (Long) c.getMethod(k(54, 17)).invoke(null);
        Object out = c.getField(k(71, 3)).get(null);
        x(k(74, 7), new Class<?>[]{String.class}, out, x + " " + y + " " + z);
    }
}
