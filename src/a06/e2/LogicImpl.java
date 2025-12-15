package a06.e2;

import java.util.ArrayList;
import java.util.List;

public class LogicImpl implements Logic{

    @Override
    public <T> List<T> find(final List<T> col) {
        List<T> match = new ArrayList<>();
        for (int i = col.size(); i > 1; i--) {
            for (int j = col.size() - 1; j > 0; j--) {
                if (col.get(i) == col.get(j)) {
                    match.add(col.get(i));
                    match.add(col.get(i));
                    System.out.println(match.toString());
                    return match;
                }
            }
        }
        return null;
    }
    
}
