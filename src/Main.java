import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.function.Predicate;

public class Main {


    static void timeAndReportQueries(String label, Predicate<String> contains, List<String> names) {
        long t0 = System.nanoTime();
        for (String s : names) contains.test(s);
        long t1 = System.nanoTime();
        double avgHitNs = (t1 - t0) / (double) Math.max(1, names.size());
        System.out.printf("%s -> Avg query time: %.1f nanosec per operation%n", label, avgHitNs);

    }

    static void printBuildStats(String label, Metrics m, int emptySlots) {
        System.out.println();
        System.out.println("=== " + label + " ===");
        System.out.printf("Capacity: %d  Occupied: %d  Empty slots: %d  Load factor: %.3f%n",
                m.capacity, m.occupied, emptySlots, m.loadFactor());
        System.out.printf("Average insert collisions: %.3f%n",
                m.occupied == 0 ? 0.0 : (double) m.insertCollisions / m.occupied);
        System.out.printf("Max insert collisions: %d%n", m.maxInsertCollisions);
    }

    public static void main(String[] args) throws Exception {
String firstPath = "C:/Users/Eric/IdeaProjects/hashing/src/first.txt";
String lastPath  = "C:/Users/Eric/IdeaProjects/hashing/src/last.txt";

        List<String> names = NameLoader.combined(firstPath, lastPath);
        System.out.println("Loaded " + names.size() + " names.");

        int capacity = (int) Math.ceil(names.size() * 2.0); // keep the load factor around 47%
        DoubleHashTable dht = new DoubleHashTable(capacity);
        long d0 = System.nanoTime();
        dht.build(names);
        long d1 = System.nanoTime();
        System.out.printf("Double Hashing build time: %.2f ms%n", (d1 - d0) / 1e6);
        printBuildStats("Double Hashing", dht.metrics, dht.emptySlots());
        timeAndReportQueries("Double Hashing", dht::contains, names);

    }
}
