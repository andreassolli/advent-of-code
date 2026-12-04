public static void main(String[] args) throws IOException {
    //Standard
    List<String> lines = Files.readAllLines(Paths.get("2026/inputs/Day.txt"));

    int squareCount = 0;
    for(int y1 = 0; y1 < lines.size(); y1++){
        String line = lines.get(y1);
        for(int x1 = 0; x1 < line.length(); x1++){
            char c1 = line.charAt(x1);
            if (c1 == '#') {
                for(int x2 = x1 + 1; x2 < line.length(); x2++){
                    char c2 = line.charAt(x2);
                    if (c2 == '#') {
                        int difference = x2 - x1;
                        if (y1 + difference < line.length()){
                          char c3 = lines.get(y1 + difference).charAt(x1);
                          char c4 = lines.get(y1 + difference).charAt(x2);
                          if (c3 == '#' && c4 == '#') squareCount += 1;
                        }
                    }
                }
            }
        }
    }

    int rotatedSquareCount = 0;
    for(int y1 = 0; y1 < lines.size(); y1++){
        String line = lines.get(y1);
        for(int x1 = 0; x1 < line.length(); x1++){
            char c1 = line.charAt(x1);
            if (c1 == '#') {
                for(int y2 = y1; y2 < lines.size(); y2++){
                    for(int x2 = x1 + 1; x2 < line.length(); x2++){
                        char c2 = lines.get(y2).charAt(x2);
                        if (c2 == '#') {
                            int differenceY = y2 - y1;
                            int differenceX = x2 - x1;
                            if (y2 + differenceX < lines.size() && x2 - differenceY >= 0 && x1 - differenceY >= 0 && y1 + differenceX < line.length()){
                              char c3 = lines.get(y1 + differenceX).charAt(x1 - differenceY);
                              char c4 = lines.get(y2 + differenceX).charAt(x2 - differenceY);
                              if (c3 == '#' && c4 == '#') rotatedSquareCount += 1;
                            }
                        }
                    }
                }
            }
        }
    }

    int part1 = squareCount;
    int part2 = rotatedSquareCount;

    System.out.println(part1);
    System.out.println(part2);
}
