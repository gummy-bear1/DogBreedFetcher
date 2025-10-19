package dogapi;
import java.io.IOException;
import java.util.*;

/**
 * This BreedFetcher caches fetch request results to improve performance and
 * lessen the load on the underlying data source. An implementation of BreedFetcher
 * must be provided. The number of calls to the underlying fetcher are recorded.
 *
 * If a call to getSubBreeds produces a BreedNotFoundException, then it is NOT cached
 * in this implementation. The provided tests check for this behaviour.
 *
 * The cache maps the name of a breed to its list of sub breed names.
 */
public class CachingBreedFetcher implements BreedFetcher {
    private final BreedFetcher fetcher;
    private final Map<String, List<String>> map = new HashMap<>();
    private int callsMade = 0;

    // TODO Task 2: Complete this class
    public CachingBreedFetcher(BreedFetcher fetcher) {
        this.fetcher = fetcher;
    }

    @Override
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException {
        String name = breed.toLowerCase();

        if (map.containsKey(name)) {
            return map.get(name);
        }

        callsMade++;
        try {
            List<String> results = fetcher.getSubBreeds(name);
            map.put(name, results);
            return results;
        } catch (BreedNotFoundException event) {
            throw event;
        }
    }
    public int getCallsMade() {
        return callsMade;
    }
}