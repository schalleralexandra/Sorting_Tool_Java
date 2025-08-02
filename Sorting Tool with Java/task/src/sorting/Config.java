package sorting;

import java.io.File;
import java.util.Arrays;

public  class Config {
    String sortingType = "natural";
    String dataType = "word";
    File inputFile;
    File outputFile;

    public static Config parseArguments(String[] args) {
        Config config = new Config();
        String[] sortingTypes = {"natural", "byCount"};
        String[] dataTypes = {"word", "line", "long"};

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-sortingType":
                    if (i + 1 >= args.length || args[i+1].startsWith("-"))
                        throw new Error("No sorting type defined!");
                    String sortingInput = args[++i];
                    if (Arrays.stream(sortingTypes).anyMatch(t -> t.equals(sortingInput))){
                        config.sortingType = sortingInput;
                    }
                    break;
                case "-dataType":
                    if (i + 1 >= args.length || args[i+1].startsWith("-"))
                        throw new Error("No data type defined!");
                    String dataInput = args[++i];
                    if (Arrays.stream(dataTypes).anyMatch(t -> t.equals(dataInput))){
                        config.dataType = dataInput;
                    }
                    break;
                case "-inputFile":
                    if (i + 1 >= args.length || args[i+1].startsWith("-"))
                        throw new Error("No input file provided!");
                    config.inputFile = new File(args[++i]);
                    break;
                case "-outputFile":
                    if (i + 1 >= args.length || args[i+1].startsWith("-"))
                        throw new Error("No output file provided!");
                    config.outputFile = new File(args[++i]);
                    break;
                default:
                    System.out.printf("\"%s\" is not a valid parameter. It will be skipped.%n", args[i]);
            }
        }
        return config;
    }
}
