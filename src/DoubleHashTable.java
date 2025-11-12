public class DoubleHashTable {
    private final String[] table;
    private int occupied = 0;
    public final Metrics metrics = new Metrics();
    private static int nextPrime( int n )
    {
        if( n % 2 == 0 )
            n++;

        for( ; !isPrime( n ); n += 2 )
            ;

        return n;
    }
    private static boolean isPrime( int n )
    {
        if( n == 2 || n == 3 )
            return true;

        if( n == 1 || n % 2 == 0 )
            return false;

        for( int i = 3; i * i <= n; i += 2 )
            if( n % i == 0 )
                return false;

        return true;
    }



    public DoubleHashTable(int desiredCapacity) {
        int m = nextPrime(desiredCapacity);
        this.table = new String[m];
        this.metrics.capacity = m;
    }
    private int h1(String k) {
        return Math.floorMod(k.hashCode(), table.length);
    }

    private int h2(String k) {
        int m = table.length;
        return 1 + Math.floorMod(k.hashCode(), m - 1);
    }

    private int insert(String k) {
        int m = table.length;
        int i = h1(k);
        int step = h2(k);
        int collisions = 0;

        while (true) {
            String cur = table[i];
            if (cur == null) {
                table[i] = k;
                occupied++;
                return collisions;
            }
            if (cur.equals(k)) { // already present. no change
                return collisions;
            }
            // probe it
            collisions++;
            i += step;
            if (i >= m) i -= m;
        }
    }

    public void build(Iterable<String> keys) {
        for (String k : keys) {
            int c = insert(k);
            metrics.insertCollisions += c;
            if (c > metrics.maxInsertCollisions) metrics.maxInsertCollisions = c;
        }
        metrics.occupied = occupied;
    }

    public boolean contains(String k) {
        int m = table.length;
        int i = h1(k);
        int step = h2(k);
        while (true) {
            String cur = table[i];
            if (cur == null) return false;
            if (cur.equals(k)) return true;
            i += step;
            if (i >= m) i -= m;
        }
    }

    public int emptySlots() { return metrics.capacity - metrics.occupied; }
}
