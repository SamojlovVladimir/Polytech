package ru.ispo.variant26;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        findViewById(R.id.open_numbers).setOnClickListener(v -> open(NumbersActivity.class));
        findViewById(R.id.open_colors).setOnClickListener(v -> open(ColorActivity.class));
        findViewById(R.id.open_buttons).setOnClickListener(v -> open(ButtonsActivity.class));
    }

    private void open(Class<? extends Activity> activity) {
        startActivity(new Intent(this, activity));
    }
}
