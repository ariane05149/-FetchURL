import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<String> urls = Arrays.asList(
                "https://www.chub.rw",
                "https://recruitment.mifotra.gov.rw",
                "https://www.example.com"
        );
        for (int i = 0; i < urls.size(); i++) {
            URLFetcherThread fetcher = new URLFetcherThread(urls.get(i));
            Thread thread = new Thread(fetcher);
            thread.setName("FetcherThread-" + (i + 1));
            thread.start();
        }
        System.out.println("Main thread continues processing...");
    }
}