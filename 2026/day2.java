import java.util.ArrayList;

public static void main(String[] args) throws IOException {

    //Single line
    BufferedReader reader = new BufferedReader(new FileReader("2026/inputs/Day.txt"));
    String line = reader.readLine();

    char[] waypoints = {'r','o','y','g','b','v'};
    int currentIndex = 0;
    int travelled = 0;
    List <Integer> sortedPath = new ArrayList<>();

    for(int i = 0; i < line.length(); i++){
        char c = line.charAt(i);
        for (int j = 0; j < waypoints.length; j++){
            if (c == waypoints[j]){
                //Part 2
                int value = 1;
                if  (j != 0) value = 6 - j;
                int left = 0;
                int right = sortedPath.size();
                while (left < right) {
                    int mid = (left + right) / 2;
                    if (sortedPath.get(mid) < value) {
                        left = mid + 1;
                    } else {
                        right = mid;
                    }
                }
                sortedPath.add(left, value);
                //Part 1
                int steps = j - currentIndex;
                if (steps < 0) steps = 6 + steps;
                if (steps == 0) steps = 6;
                travelled += steps;
                currentIndex = j;
                System.out.println("Current: " + currentIndex + " Steps: " + steps + " Travelled: " + travelled);
                break;
            }
        }
    }

    //Part 2
    int currentIndexPart2 = 0;
    int travelledPart2 = 0;
    for (int i = 0; i < sortedPath.size(); i++){
        for (int j = 0; j < waypoints.length; j++){
            if (sortedPath.get(i) == 6 - j){
                int steps = j - currentIndexPart2;
                if (steps < 0) steps = 6 + steps;
                if (steps == 0) steps = 6;
                travelledPart2 += steps;
                currentIndexPart2 = j;
                break;
            }
        }
    }

    int part1 = travelled;
    int part2 = travelledPart2;

    System.out.println(part1);
    System.out.println(part2);
}
