package ru.ispo.variant16;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import java.util.ArrayList;

public class TaskListActivity extends Activity {
    private final ArrayList<String> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setTitle(R.string.task_list);
        setContentView(R.layout.activity_list);

        // список переживает поворот экрана
        if (state != null) {
            ArrayList<String> saved = state.getStringArrayList("items");
            if (saved != null) items.addAll(saved);
        }

        EditText input = findViewById(R.id.input);
        ListView list = findViewById(R.id.list);
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        list.setAdapter(adapter);

        findViewById(R.id.add_star).setOnClickListener(v -> input.append("*"));
        findViewById(R.id.add_to_list).setOnClickListener(v -> adapter.add(input.getText().toString()));
        findViewById(R.id.clear).setOnClickListener(v -> adapter.clear());
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putStringArrayList("items", new ArrayList<>(items));
    }
}
