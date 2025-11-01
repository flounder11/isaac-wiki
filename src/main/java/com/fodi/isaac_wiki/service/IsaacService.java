package com.fodi.isaac_wiki.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fodi.isaac_wiki.model.Item;
import com.fodi.isaac_wiki.model.ItemsData;
import org.apache.commons.lang3.StringEscapeUtils;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.w3c.dom.ls.LSOutput;
import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Optional;

@Service
public class IsaacService {
    private static final ObjectMapper mapper = new ObjectMapper();
    private static ItemsData itemsData;
    private final String MY_MEMORY_API = "https://api.mymemory.translated.net/get?q={description}!&langpair=en|ru";

    public String translate(String description) {
        try {
            String encodedText = URLEncoder.encode(description, "UTF-8");
            String url = MY_MEMORY_API.replace("{description}", encodedText);
            URL apiURL = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) apiURL.openConnection();

            BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();
            while ((inputLine = br.readLine()) != null) {
                response.append(inputLine);
            }
            br.close();

            String jsonString = response.toString();
            System.out.println(jsonString);
            JSONObject json = new JSONObject(jsonString);
            JSONObject responseData = json.getJSONObject("responseData");
            String translatedText = responseData.getString("translatedText");
            System.out.println(translatedText);
            String result = StringEscapeUtils.unescapeJava(translatedText);
            System.out.println("Успешный перевод текста " + result);
            return result;
        } catch (Exception e) {
            System.out.println("Ошибка перевода");
            return description;
        }

    }

    public static void loadData() {
        try {
            String currentDir = System.getProperty("user.dir");
            File file = new File(currentDir + "/isaac-items.json");
            itemsData = mapper.readValue(file, ItemsData.class);
            System.out.println("Данные успешно подгружены");

        } catch (Exception e) {
            System.err.println("Ошибка загрузки данных: " +  e.getMessage());
        }
    }

    public Object findItemByName(String name) {
        if (itemsData == null) {
            return Optional.empty();
        }

        for (Item item: itemsData.getPassive()) {
            if (item.getName().equalsIgnoreCase(name)) {
                String descriptionTranslate = translate(item.getDescription());
                item.setDescription(descriptionTranslate);
                String json = mapper.writeValueAsString(item);
                System.out.println(json);
                return json;
            }
        }

        return Optional.empty();
    }
}
