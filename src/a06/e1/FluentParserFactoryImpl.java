package a06.e1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

public class FluentParserFactoryImpl implements FluentParserFactory {

    @Override
    public FluentParser<Integer> naturals() {

        return new FluentParser<Integer>() {
            private int counter = 0;

            @Override
            public FluentParser<Integer> accept(Integer value) {
                if(value.equals(counter)) {
                    counter++;
                    return this;
                } else {
                    throw new IllegalStateException();
                }
            }
        };

    }

    @Override
    public FluentParser<List<Integer>> incrementalNaturalLists() {

        return new FluentParser<List<Integer>>() {
            private List<Integer> list = new ArrayList<>();
            private int counter = 0;

            @Override
            public FluentParser<List<Integer>> accept(List<Integer> value) {
                if(value.equals(list)) {
                    list.add(counter);
                    counter++;
                    return this;
                } else {
                    throw new IllegalStateException();
                }
            }
        };

    }

    @Override
    public FluentParser<Integer> repetitiveIncrementalNaturals() {
        
        return new FluentParser<Integer>() {
            private int counter = 0;
            private List<Integer> list = new ArrayList<>();

            @Override
            public FluentParser<Integer> accept(Integer value) {
                System.out.println(list.toString());
                if (value.equals(list.get(list.size()-1))) {
                    list.add(counter);
                    counter++;
                    return this;
                } else {
                    throw new IllegalStateException();
                }
            }
        };
    }

    @Override
    public FluentParser<String> repetitiveIncrementalStrings(String s) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'repetitiveIncrementalStrings'");
    }

    @Override
    public FluentParser<Pair<Integer, List<String>>> incrementalPairs(int i0, UnaryOperator<Integer> op, String s) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'incrementalPairs'");
    }
    
}
