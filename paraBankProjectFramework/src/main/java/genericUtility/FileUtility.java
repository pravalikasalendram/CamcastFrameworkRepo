
package genericUtility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class FileUtility {
	public String readingData(String key) throws Exception {
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(new FileReader("./src/test/resources/ConfigureData/parabank.json"));
		JSONObject jobj = (JSONObject) obj;

		String data = jobj.get(key).toString();
		return data;
	}
}
