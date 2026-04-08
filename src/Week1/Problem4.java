import java.util.*;

public class Problem4 {

    // Generate n-grams
    public static Set<String> getNGrams(String text, int n) {
        String[] words = text.split(" ");
        Set<String> grams = new HashSet<>();

        for (int i = 0; i <= words.length - n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; j++) {
                sb.append(words[i + j]).append(" ");
            }
            grams.add(sb.toString().trim());
        }

        return grams;
    }

    // Calculate similarity
    public static double calculateSimilarity(String doc1, String doc2) {
        Set<String> set1 = getNGrams(doc1, 3);
        Set<String> set2 = getNGrams(doc2, 3);

        int match = 0;
        for (String s : set1) {
            if (set2.contains(s)) {
                match++;
            }
        }

        return (match * 100.0) / set1.size();
    }

    public static void main(String[] args) {

        String doc1 = "this is a sample document for plagiarism detection";
        String doc2 = "this is a test document for plagiarism check";

        double similarity = calculateSimilarity(doc1, doc2);

        System.out.println("Similarity: " + similarity + "%");

        if (similarity > 50) {
            System.out.println("⚠️ Plagiarism Detected!");
        } else {
            System.out.println("No plagiarism.");
        }
    }
}