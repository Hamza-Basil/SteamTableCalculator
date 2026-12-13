package steamtables;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
public abstract class Table{

    protected List<String[]> readRows(String path, int headerLines) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path));
        List<String[]> rows = new ArrayList<>();

        for (int i=headerLines; i<lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            String[] c=line.split("[,;\\t]");
            boolean broken=false;
            for (int j = 0; j < c.length; j++) {
                c[j] = c[j].trim().replace("\"", "");
                if (c[j].isEmpty() || c[j].startsWith("#")) broken = true;   // empty or #VALUE!
            }
            if (!broken) rows.add(c);
        }
        return rows;
    }

    protected static double num(String s) {
        return Double.parseDouble(s);
    }

    protected static double LE(double x, double x0, double x1, double y0, double y1) { //LE stands for linear interpolation
        if (x1 == x0) {
            return y0;
        }
        else{
        return y0+(x-x0)*(y1-y0)/(x1-x0);
    }}
}
