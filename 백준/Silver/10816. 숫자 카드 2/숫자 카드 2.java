
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Map<Integer , Integer> map = new HashMap<>();
        int n = Integer.parseInt(br.readLine());
        StringTokenizer cards = new StringTokenizer(br.readLine());

        int m = Integer.parseInt(br.readLine());
        StringTokenizer queryies = new StringTokenizer(br.readLine());

        for(int i=0 ; i<n; i++){
            int card = Integer.parseInt(cards.nextToken());
            map.put(card , map.getOrDefault(card , 0) + 1);
        }

        StringBuilder output = new StringBuilder();
        for(int j = 0 ; j<m; j++){

            int value = Integer.parseInt(queryies.nextToken());

            output.append(map.getOrDefault(value , 0));
            output.append(" ");
        }
        System.out.println(output);
    }
}
