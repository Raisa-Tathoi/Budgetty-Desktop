package persistence;

// All persistence code is modelled after the Sample Application provided in Phase 2 instructions

import model.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;


// Represents a reader that reads pet from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads pet from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Pet read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parsePet(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses pet from JSON object and returns it
    private Pet parsePet(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String month = jsonObject.getString("month");
        Pet p = new Pet(name, month);
        addIncomes(p, jsonObject);
        addExpenses(p, jsonObject);
        return p;
    }

    // MODIFIES: pet
    // EFFECTS: parses incomes from JSON object and adds them to pet
    private void addIncomes(Pet p, JSONObject jsonObject) {
        JSONObject incomes = jsonObject.getJSONObject("incomes");
        JSONArray jsonArray = incomes.getJSONArray("income");
        for (Object json : jsonArray) {
            JSONObject nextIncome = (JSONObject) json;
            addIncome(p, nextIncome);
        }
    }

    // MODIFIES: pet
    // EFFECTS: parses expenses from JSON object and adds them to pet
    private void addExpenses(Pet p, JSONObject jsonObject) {
        JSONObject expenses = jsonObject.getJSONObject("expenses");
        JSONArray jsonArray = expenses.getJSONArray("expense");
        for (Object json : jsonArray) {
            JSONObject nextExpense = (JSONObject) json;
            addExpense(p, nextExpense);
        }
    }

    // MODIFIES: pet
    // EFFECTS: parses income from JSON object and adds it to pet
    private void addIncome(Pet p, JSONObject jsonObject) {
        String month = jsonObject.getString("month");
        int amount = jsonObject.getInt("amount");
        Income income = new Income(amount, month);
        p.getIncomes().add(income);
    }

    // MODIFIES: pet
    // EFFECTS: parses expense from JSON object and adds it to pet
    private void addExpense(Pet p, JSONObject jsonObject) {
        String month = jsonObject.getString("month");
        int amount = jsonObject.getInt("amount");
        String category = jsonObject.getString("category");
        Expense expense = new Expense(amount, month, category);
        p.getExpenses().add(expense);
    }
}

