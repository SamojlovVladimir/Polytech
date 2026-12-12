package ru.ispo.variant26;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ColorActivity extends Activity {
    private TextView first;
    private TextView second;
    private View screen;
    private int labelBackground;
    private int labelText;
    private int screenBackground;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setTitle(R.string.colors);
        setContentView(R.layout.activity_color);

        first = findViewById(R.id.color_label_1);
        second = findViewById(R.id.color_label_2);
        screen = findViewById(R.id.color_screen);

        int white = getColor(R.color.white);
        labelBackground = state == null ? white : state.getInt("labelBackground");
        labelText = state == null ? getColor(R.color.black) : state.getInt("labelText");
        screenBackground = state == null ? white : state.getInt("screenBackground");
        applyLabelColors();
        screen.setBackgroundColor(screenBackground);

        View.OnClickListener changeLabels = view -> {
            Button button = (Button) view;
            labelBackground = backgroundColor(button);
            labelText = button.getCurrentTextColor();
            applyLabelColors();
        };
        findViewById(R.id.red_green).setOnClickListener(changeLabels);
        findViewById(R.id.yellow_blue).setOnClickListener(changeLabels);
        findViewById(R.id.black_white).setOnClickListener(changeLabels);

        View.OnClickListener changeScreen = view -> {
            screenBackground = backgroundColor(view);
            screen.setBackgroundColor(screenBackground);
        };
        findViewById(R.id.background_red).setOnClickListener(changeScreen);
        findViewById(R.id.background_blue).setOnClickListener(changeScreen);
        findViewById(R.id.background_black).setOnClickListener(changeScreen);
    }

    private int backgroundColor(View view) {
        return ((ColorDrawable) view.getBackground()).getColor();
    }

    private void applyLabelColors() {
        for (TextView label : new TextView[] {first, second}) {
            GradientDrawable background = (GradientDrawable) label.getBackground().mutate();
            background.setColor(labelBackground);
            label.setTextColor(labelText);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putInt("labelBackground", labelBackground);
        state.putInt("labelText", labelText);
        state.putInt("screenBackground", screenBackground);
    }
}
