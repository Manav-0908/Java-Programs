import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Playlist {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] songs = new int[n];
        for (int i = 0; i < n; i++) {
            songs[i] = Integer.parseInt(st.nextToken());
        }
        
        HashMap<Integer, Integer> last = new HashMap<>();
        int left = 0;
        int best = 0;
        int i = 0;
        
        while (i < n) {
            if (last.containsKey(songs[i]) && last.get(songs[i]) >= left) {
                left = last.get(songs[i]) + 1;
            }
            last.put(songs[i], i);
            best = Math.max(best, i - left + 1);
            i++;
        }
        
        System.out.println(best);
    }
}