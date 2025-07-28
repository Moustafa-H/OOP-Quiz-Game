package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JsonFileReader {
    public List<Map<String, Object>> getQuestionMap() {
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = null;
        try {
            jsonNode = objectMapper.readTree(new File("src/main/resources/questions.json"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        List<Map<String, Object>> result = new ArrayList<>();

        for (JsonNode currentNode : jsonNode) {
            String text = currentNode.get("text").asText();
            String correct = currentNode.get("correct").asText();

            JsonNode answersNode = currentNode.get("answers");
            List<String> answers = new ArrayList<String>();
            for (JsonNode answer : answersNode) {
                answers.add(answer.asText());
            }

            Map<String, Object> res = new HashMap<String, Object>();

            res.put("text", text);
            res.put("correct", correct);
            res.put("answers", answers);

            result.add(res);
        }

        return result;
    }
}
