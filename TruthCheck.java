import java.util.*;

public class TruthCheckAnalyzer {

    // Fake news indicator keywords
    static String[] fakeKeywords = {
        "shocking", "miracle", "secret", "click here",
        "government hiding", "100% cure", "breaking scandal",
        "unbelievable", "viral rumor"
    };

    // Method to analyze news
    public static String analyzeNews(String newsText) {

        newsText = newsText.toLowerCase();

        int score = 100;

        for(String word : fakeKeywords){
            if(newsText.contains(word)){
                score -= 15;
            }
        }

        if(score >= 70){
            return "✔ Likely Genuine News\nCredibility Score: " + score + "%";
        }
        else{
            return "⚠ Possible Fake or Misleading News\nCredibility Score: " + score + "%";
        }
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TruthCheck Fake News Detector =====");
        System.out.println("Enter News Content:");

        String news = sc.nextLine();

        String result = analyzeNews(news);

        System.out.println("\nAnalysis Result:");
        System.out.println(result);

        sc.close();
    }
}