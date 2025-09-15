package conceptmain.utilities;

public class TestContext {

    private static String WorkOrderName;

    public static void setWorkOrderName(String name){
        WorkOrderName=name;
    }
    public static String getWorkOrderName(){
        return WorkOrderName;
    }
}
