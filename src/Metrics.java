public class Metrics {
    public long insertCollisions = 0;
    public long maxInsertCollisions = 0;
    public int capacity = 0;
    public int occupied = 0;
    public double loadFactor() { return capacity == 0 ? 0.0 : (double) occupied / capacity; }
}
