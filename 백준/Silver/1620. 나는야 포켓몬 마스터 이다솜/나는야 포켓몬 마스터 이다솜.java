
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine();

        StringTokenizer number = new StringTokenizer(line);

        int numOfPokemon = Integer.parseInt(number.nextToken());
        int numOfSolution = Integer.parseInt(number.nextToken());
        Map<Integer , String> pokemonMap = new HashMap<>();
        Map<String , Integer> pokemonMap2 = new HashMap<>();
        for(int i = 0; i<numOfPokemon; i++){
            String nameOfPokemon = br.readLine();
            pokemonMap.put(i + 1 , nameOfPokemon);
            pokemonMap2.put(nameOfPokemon , i+1);
        }

        for(int i=0; i<numOfSolution; i++){
            String solution = br.readLine();
            if(Character.isDigit(solution.charAt(0))){
                System.out.println(pokemonMap.get(Integer.parseInt(solution)));
            }else System.out.println(pokemonMap2.get(solution));
        }

    }
}
