package ru.ispo.variant16;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class ButtonsActivity extends Activity {
    private final int[] buttonIds = {R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4};

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setTitle(R.string.task_buttons);
        setContentView(R.layout.activity_buttons);

        // один обработчик на все кнопки, привязка в коде
        View.OnClickListener markPressed = view -> ((Button) view).setText(R.string.pressed);
        for (int id : buttonIds) {
            Button button = findViewById(id);
            button.setFreezesText(true);
            button.setOnClickListener(markPressed);
        }
    }
}
