package sorting;

import java.io.*;
import java.util.*;

public class Main {

    public static void main(final String[] args) throws IOException {
        Config config = Config.parseArguments(args);
        List<String> input = readInput(config);

        if (config.dataType.equals("long")){
            List<Long> longs = parseNumbers(input);
            Comparator<Long> cmp = Comparator.naturalOrder();
            processData(longs, "numbers", config, cmp);
        } else {
            String label = config.dataType.equals("line")
                    ? "lines" : "words";
            Comparator<String> comparator = Comparator.naturalOrder();
            processData(input, label, config, comparator);
        }

    }

    private static List<Long> parseNumbers(List<String> input) {
        List<Long> longs = new ArrayList<>();
        for (String s : input) {
            try {
                longs.add(Long.parseLong(s));
            } catch (NumberFormatException e) {
                System.out.printf("\"%s\" is not a long. It will be skipped.%n", s);
            }
        }
        return longs;
    }

    private static <T> void processData(List<T> data, String label, Config conf, Comparator<T> comp) throws IOException {
        String result =  "";
        if (conf.sortingType.equals("natural")) {
            result = printSorted(data, label, comp);
        } else {
            result = printByCount(data,label, comp);
        }
        if (conf.outputFile != null) {
            printFile(conf, result);
        } else {
            System.out.println(result);
        }
    }

    private static void printFile(Config conf, String result) throws IOException {
        try (FileWriter writer = new FileWriter(conf.outputFile)) {
            writer.write(result);
        }
    }


    private static List<String> readInput(Config config) {
        List<String> input = new ArrayList<>();
        Scanner scanner = null;

        try {
            InputStream is = config.inputFile != null
                    ? new FileInputStream(config.inputFile)
                    : System.in;
            scanner = new Scanner(is);

            if (config.dataType.equals("line")){
                while (scanner.hasNextLine()) {
                    input.add(scanner.nextLine());
                }
            } else {
                while (scanner.hasNext()){
                    input.add(scanner.next());
                }
            }
        } catch (FileNotFoundException e) {
            throw new Error("File not found: " + config.inputFile);
        } finally {
            if (scanner != null) scanner.close();
        }
        return input;
    }

    private static <T> String printByCount(List<T> data, String label, Comparator<T> comparator) {
        Map<T, Integer> counts = new HashMap<>();
        data.forEach(item -> counts.put(item, counts.getOrDefault(item, 0) + 1));

        List<Map.Entry<T, Integer>> entries = new ArrayList<>(counts.entrySet());
        entries.sort((entry1, entry2) ->{
            int compFreq = entry1.getValue().compareTo(entry2.getValue());
            return compFreq != 0 ? compFreq : comparator.compare(entry1.getKey(), entry2.getKey());
        });

        int total = data.size();

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Total %s: %d.%n", label,data.size()));
        entries.forEach(entry -> {
            int percentage = entry.getValue() * 100 / total;
            sb.append(String.format(
                    "%s: %d time(s), %d%%%n",
                    entry.getKey(), entry.getValue(), percentage
            ));
        });
        return sb.toString();
    }

    private static <T> String printSorted(List<T> data, String label, Comparator<T> comparator) {
        Collections.sort(data, comparator);

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Total %s: %d.%n", label,data.size()));


        if ("lines".equals(label)) {
            sb.append("Sorted data: \n");
            data.forEach(t -> sb.append(t).append("\n"));
        } else {
            sb.append("Sorted data: ");
            data.forEach(t -> sb.append(t).append(" "));
        }
        return sb.toString();
    }
}
