package ru.ispo.variant16;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class CalcActivity extends Activity {
    private EditText num1;
    private EditText num2;
    private TextView result;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setTitle(R.string.task_calc);
        setContentView(R.layout.activity_calc);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        result = findViewById(R.id.result);
        result.setFreezesText(true);

        View.OnClickListener calc = view -> calculate(((Button) view).getText().toString());
        findViewById(R.id.plus).setOnClickListener(calc);
        findViewById(R.id.minus).setOnClickListener(calc);
        findViewById(R.id.multiply).setOnClickListener(calc);
        findViewById(R.id.divide).setOnClickListener(calc);
    }

    private void calculate(String op) {
        long a, b;
        try {
            a = Long.parseLong(num1.getText().toString());
            b = Long.parseLong(num2.getText().toString());
        } catch (NumberFormatException e) {
            result.setText(R.string.enter_numbers);
            return;
        }

        String answer;
        if (op.equals("+")) answer = String.valueOf(a + b);
        else if (op.equals("-")) answer = String.valueOf(a - b);
        else if (op.equals("*")) answer = String.valueOf(a * b);
        else if (b == 0) {
            result.setText(R.string.div_zero);
            return;
        } else if (a % b == 0) answer = String.valueOf(a / b);
        else answer = String.valueOf((double) a / b);

        result.setText(a + op + b + "=" + answer);
    }
}
