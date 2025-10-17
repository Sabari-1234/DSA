package zoho;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Set;

public class MapGroupByParse {

    enum Context { MAP_GROUPBY, NORMAL }
    private static final Set<String> filterParams = Set.of("0","1","2","3");

    public static void main(String[] args) {
        String input = "sum(col1,map_Groupby(sum(sales),col2,col3),"
                + "map_groupby(map_groupBy(sum(Map_groupby(hasjdhajs,avg(sales,sjdhsjhd)),col5,col6),col4,bjhjh), 2         ))";
         input = "map_Groupby(sum(sales),col2,col3  ,  0  )";
        String fixed = fixMapGroupBy(input);
        System.out.println("Original: " + input);
        System.out.println("Fixed   : " + fixed);
    }

    public static String fixMapGroupBy(String input) {
        StringBuilder sb = new StringBuilder();
        Deque<Context> stack = new ArrayDeque<>();
        final String KEY = "map_groupby(";//No I18N
        int lastCommaIndex = -1;
        for (int i = 0; i < input.length();) {
            if (i + KEY.length() <= input.length() && input.regionMatches(true, i, KEY, 0, KEY.length())) {
                sb.append(input, i, i + KEY.length());
                stack.push(Context.MAP_GROUPBY);
                i += KEY.length();
            }else {
                char c = input.charAt(i);
                switch (c) {
                    case '(':
                        sb.append(c);
                        stack.push(Context.NORMAL);
                        break;
                    case ')':
                        if (!stack.isEmpty() && stack.pop() == Context.MAP_GROUPBY) {
                            String currentParam = sb.substring(lastCommaIndex + 1);
                            if (filterParams.contains(currentParam.trim())) {
                                sb.setLength(sb.length() - (currentParam.length()+1));
                            }
                            sb.append(",3)");
                        } else {
                            sb.append(')');
                        }
                        break;
                    case ',':
                        lastCommaIndex = sb.length();
                    default:
                        sb.append(c);
                }
                i++;
            }
        }
        return sb.toString();
    }
}
