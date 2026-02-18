package conceptmain.utilities;

import java.util.ArrayList;
import java.util.List;

public class AssociatedtestContext {

    private static List<String> WorkOrderNames = new ArrayList<>();

    public static void setWorkOrderName(String name){

        WorkOrderNames.add(name);
    }
    public static String getWorkOrderName(){

        return WorkOrderNames.isEmpty() ? null : WorkOrderNames.get(WorkOrderNames.size() - 1);
    }
    public static List<String> getAllWorkOrderNames() {
        return WorkOrderNames;
    }
}
