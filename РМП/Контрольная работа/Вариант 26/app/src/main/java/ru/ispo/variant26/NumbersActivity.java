package ru.ispo.variant26;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;

public class NumbersActivity extends Activity {
    private final ArrayList<String> saved = new ArrayList<>();
    private int lastNumber;
    private TextView sequence;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setTitle(R.string.numbers);
        setContentView(R.layout.activity_numbers);

        sequence = findViewById(R.id.sequence);
        HorizontalScrollView scroll = findViewById(R.id.sequence_scroll);
        if (state != null) {
            lastNumber = state.getInt("lastNumber");
            sequence.setText(state.getString("sequence", getString(R.string.zero)));
            ArrayList<String> previous = state.getStringArrayList("saved");
            if (previous != null) saved.addAll(previous);
        }

        ListView list = findViewById(R.id.saved_sequences);
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, saved);
        list.setAdapter(adapter);

        findViewById(R.id.next_number).setOnClickListener(v -> {
            sequence.append(" " + ++lastNumber);
            scroll.post(() -> scroll.fullScroll(View.FOCUS_RIGHT));
        });
        findViewById(R.id.add).setOnClickListener(v -> adapter.add(sequence.getText().toString()));
        findViewById(R.id.clear_text).setOnClickListener(v -> {
            lastNumber = 0;
            sequence.setText(R.string.zero);
            scroll.scrollTo(0, 0);
        });
        findViewById(R.id.clear_list).setOnClickListener(v -> adapter.clear());
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putInt("lastNumber", lastNumber);
        state.putString("sequence", sequence.getText().toString());
        state.putStringArrayList("saved", new ArrayList<>(saved));
    }
}
