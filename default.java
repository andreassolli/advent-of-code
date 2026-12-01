public static void main(String[] args) throws IOException {
    //Standard
    List<String> lines = Files.readAllLines(Paths.get("2026/inputs/Day.txt"));

    for(String line: lines){

    }

    //Single line
    BufferedReader reader = new BufferedReader(new FileReader("2026/inputs/Day.txt"));
    String line = reader.readLine();

    for(int i = 0; i < line.length(); i++){
        char c = line.charAt(i);
    }

    int part1 = 0;
    int part2 = 0;

    System.out.println(part1);
    System.out.println(part2);
}
