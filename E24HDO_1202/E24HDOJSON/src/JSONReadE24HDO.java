import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.JsonObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.Reader;

public class JSONReadE24HDO{
    String inputPath = "orarendE24HDO.json";
    JSONObject jsonObject;
    JSONObject rootObject;
    JSONArray classes;

    public JSONReadE24HDO(){
        JSONParser parser = new JSONParser();
        try{
            Reader reader = new FileReader(inputPath);
            this.jsonObject = (JSONObject) parser.parse(reader);
            this.rootObject = (JSONObject) this.jsonObject.get("E24HDO_orarend");
            this.classes = (JSONArray) this.rootObject.get("ora");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void printClasses(){
        for(Object obj : this.classes){
            JSONObject ora = (JSONObject) obj;

            String targy = (String) ora.get("targy");
            String helyszin = (String) ora.get("helyszin");
            String oktato = (String) ora.get("oktató");
            String szak = (String) ora.get("szak");

            JSONObject idopont = (JSONObject) ora.get("idopont");
            String nap = (String) idopont.get("nap");
            long tol = (Long) idopont.get("tol");
            long ig = (Long) idopont.get("ig");
            System.out.println(targy + " (" + nap + " " + tol + "-" + ig + ") - " + oktato + ", " + helyszin + "/" + szak);
        }
    }

}
