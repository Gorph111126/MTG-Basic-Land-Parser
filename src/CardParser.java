import org.json.*;
import java.io.*;


public class CardParser {

    public static void parseCards(String[] args){

        try{
            FileInputStream file = new FileInputStream("src/all-cards-20250803092158.json");
            JSONTokener tokener = new JSONTokener(file);
            JSONArray allCards = new JSONArray(tokener);
            JSONObject card;
            FileWriter csvWriter = new FileWriter("basic-lands.csv");
            csvWriter.append("name,set_name,collector_number,set,type_line\n");

            int numLands = 0;

            for (int i=0;i<allCards.length(); i++) {
                card = allCards.getJSONObject(i);
                System.out.println(i + " Cards Searched");
                if(card.optString("type_line").startsWith("Basic Land")){
                    numLands++;
                    System.out.println(numLands + " Lands");
                    String name = escape(card.optString("name"));
                    String setName = escape(card.optString("set_name"));
                    String collectorNumber = escape(card.optString("collector_number"));
                    String setCode = escape(card.optString("set"));

                    JSONArray finishes = card.optJSONArray("finishes");
                    JSONArray games = card.optJSONArray("games");
                    if(games == null || arrayContains(games,"paper")){
                        if (finishes != null) {
                            for (int j = 0; j < finishes.length(); j++) {
                                String finish = escape(finishes.getString(j));

                                csvWriter.append(String.format("%s,%s,%s,%s,%s\n",
                                        setName, setCode, name, collectorNumber,  finish));
                            }
                        }}
                    csvWriter.flush();
                    System.out.println("Last card written: " + setCode + collectorNumber);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    private static String escape(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"")) {
            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }
        return value;
    }
    private static boolean arrayContains(JSONArray array, String value) {
        for (int i = 0; i < array.length(); i++) {
            if (value.equals(array.optString(i))) {
                return true;
            }
        }
        return false;
    }
}
