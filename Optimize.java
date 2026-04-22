import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Optimize {

    public static void main(String[] args) throws Exception {
        ArrayList<String> data = new ArrayList<>();
        Scanner file = new Scanner(new File("mydata.txt"));

        while (file.hasNextLine()) {
            String line = file.nextLine().trim();
            if (!line.equals("")) {
                data.add(line);
            }
        }
        file.close();

        int minProbes = Integer.MAX_VALUE;
        int count = 0;


        for (int a = 0; a < 5; a++)
        for (int b = 0; b < 5; b++)
        for (int c = 0; c < 5; c++)
        for (int d = 0; d < 5; d++)
        for (int e = 0; e < 5; e++)
        for (int f = 0; f < 5; f++)
        for (int g = 0; g < 5; g++)
        for (int h = 0; h < 5; h++)
        
        
        for (int i = 0; i < 5; i++) {

            int[] weights = {a, b, c, d, e, f, g, h, i};

            LPHashTable table = new LPHashTable(37);
            table.setWeights(weights);
            table.resetProbeCount();

            boolean success = true;

            for (String s : data) {
                table.insert(s);
            }
            
            int probes = table.getProbeCount();
            
            if (probes < minProbes) {
                minProbes = probes;
                count = 1;
            } else if (probes == minProbes) {
                count++;
            }

            if (success) {
                probes = table.getProbeCount();

                if (probes < minProbes) {
                    minProbes = probes;
                    count = 1;
                } else if (probes == minProbes) {
                    count++;
                }
            }
        }

        System.out.println(minProbes + " " + count);
    }
}