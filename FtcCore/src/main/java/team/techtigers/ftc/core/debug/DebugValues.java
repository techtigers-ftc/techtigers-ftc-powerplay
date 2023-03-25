package team.techtigers.ftc.core.debug;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;

public class DebugValues{
    public static HashMap<String, Double> debugValues = new HashMap<String, Double>();

    public static void Set(String param, double value){
        debugValues.put(param,value);
        debugValues.put("tag",0.0);
    }

    public static void clear(){
        debugValues.clear();
        debugValues.put("tag", 0.0);
    }

    public static JSONObject getJson() throws JSONException {
        JSONObject debugValuesObj = new JSONObject();
        for(String Key: debugValues.keySet()){
            debugValuesObj.put(Key,debugValues.get(Key));
        }
        return debugValuesObj;
    }
}
