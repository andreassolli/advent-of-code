import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public static void main(String[] args) throws IOException {

    //Standard
    List<String> lines = Files.readAllLines(Paths.get("2026/inputs/Day.txt"));

    Map <String, Integer> Occurences = new HashMap<>();
    for(String line: lines){
        if (Occurences.containsKey(line)){
            Occurences.put(line, Occurences.get(line) + 1);
        } else {
            Occurences.put(line, 1);
        }
    }

    int amount = 3;
    int[][] top = new int[amount][2];
    int[][] bottom = new int[amount][2];

    for (Map.Entry<String, Integer> entry : Occurences.entrySet()) {
        int key = Integer.parseInt(entry.getKey());
        int count = entry.getValue();

        for (int i = 0; i < amount; i++) {
            if (count > top[i][0]) {
                for (int j = top.length - 1; j > i; j--) {
                    top[j][0] = top[j - 1][0];
                    top[j][1] = top[j - 1][1];
                }
                top[i][0] = count;
                top[i][1] = key;
                break;
            }
        }

        for (int i = 0; i < amount; i++) {
            if (bottom[i][0] == 0 || count < bottom[i][0]) {
                for (int j = bottom.length - 1; j > i; j--) {
                    bottom[j][0] = bottom[j - 1][0];
                    bottom[j][1] = bottom[j - 1][1];
                }
                bottom[i][0] = count;
                bottom[i][1] = key;
                break;
            }
        }
    }

    int part1 = 1;

    for (int i = 0; i < top.length; i++) part1 *= top[i][1];

    int part2 = 1;

    for (int i = 0; i < bottom.length; i++) part2 *= bottom[i][1];

    System.out.println(part1);
    System.out.println(part2);
}
