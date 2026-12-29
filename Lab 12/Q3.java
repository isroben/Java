
import java.util.ArrayList;
import java.util.List;

// Observer Interface
interface Observer {
    void update(String news);
}

// Subject Interface
interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers();
}

// NewsAgency Class (Subject)
class NewsAgency implements Subject {

    private List<Observer> observers = new ArrayList<>();
    private String news;

    // Register an observer
    public void attach(Observer observer) {
        observers.add(observer);
    }

    // Remove an observer
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    // Notify all registered observers
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(news);
        }
    }

    // Update news and notify observers
    public void setNews(String news) {
        this.news = news;
        notifyObservers();
    }
}

// NewsChannel Class (Observer)
class NewsChannel implements Observer {

    private String channelName;

    public NewsChannel(String channelName) {
        this.channelName = channelName;
    }

    // Receive news updates
    public void update(String news) {
        System.out.println(channelName +
                " received news: " + news);
    }
}

// Main Class
public class Q3 {

    public static void main(String[] args) {

        // Create NewsAgency object
        NewsAgency agency = new NewsAgency();

        // Create NewsChannel observers
        NewsChannel channel1 =
                new NewsChannel("ABC News");

        NewsChannel channel2 =
                new NewsChannel("BBC News");

        NewsChannel channel3 =
                new NewsChannel("CNN News");

        // Register observers with NewsAgency
        agency.attach(channel1);
        agency.attach(channel2);
        agency.attach(channel3);

        // Update news
        System.out.println("First News Update:");
        agency.setNews("New technology launched!");

        System.out.println("\nSecond News Update:");
        agency.setNews("India wins the cricket match!");

        // Remove one observer
        agency.detach(channel3);

        System.out.println("\nThird News Update:");
        agency.setNews("Weather alert issued!");
    }
}
