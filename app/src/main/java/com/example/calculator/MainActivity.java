package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;


public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    TextView resultTv, expressionTv;
    MaterialButton buttonC, buttonBrackOpen, buttonBrackClose;
    MaterialButton buttonDivide, buttonMultiply, buttonPlus, buttonMinus, buttonEquals;
    MaterialButton button0, button1, button2, button3, button4, button5, button6, button7, button8, button9;
    MaterialButton buttonAC, buttonDot;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        resultTv = findViewById(R.id.result_tv);
        expressionTv = findViewById(R.id.expression_tv);

        buttonC = setupButton(R.id.button_C);
        buttonBrackOpen = setupButton(R.id.open_bracket);
        buttonBrackClose = setupButton(R.id.close_bracket);
        buttonDivide = setupButton(R.id.divide);
        buttonMultiply = setupButton(R.id.multiply);
        buttonPlus = setupButton(R.id.add);
        buttonMinus = setupButton(R.id.subtract);
        buttonEquals = setupButton(R.id.equals);
        button0 = setupButton(R.id.button_0);
        button1 = setupButton(R.id.button_1);
        button2 = setupButton(R.id.button_2);
        button3 = setupButton(R.id.button_3);
        button4 = setupButton(R.id.button_4);
        button5 = setupButton(R.id.button_5);
        button6 = setupButton(R.id.button_6);
        button7 = setupButton(R.id.button_7);
        button8 = setupButton(R.id.button_8);
        button9 = setupButton(R.id.button_9);
        buttonAC = setupButton(R.id.button_ac);
        buttonDot = setupButton(R.id.button_dot);
    }

    MaterialButton setupButton(int id) {
        MaterialButton button = findViewById(id);
        button.setOnClickListener(this);
        return button;
    }

    @Override
    public void onClick(View view) {
        MaterialButton button = (MaterialButton) view;
        String buttonText = button.getText().toString();
        String dataToCalculate = expressionTv.getText().toString();

        switch (buttonText) {
            case "AC":
                expressionTv.setText("");
                resultTv.setText("0");
                return;
            case "=":
                expressionTv.setText(resultTv.getText());
                return;
            case "C":
                if (!dataToCalculate.isEmpty()) {
                    dataToCalculate = dataToCalculate.substring(0, dataToCalculate.length() - 1);
                }
                break;
            default:
                if (dataToCalculate.equals("0") && buttonText.matches("[0-9]")) {
                    dataToCalculate = buttonText;
                } else {
                    dataToCalculate = dataToCalculate + buttonText;
                }
                break;
        }

        expressionTv.setText(dataToCalculate);

        if (dataToCalculate.isEmpty()) {
            resultTv.setText("0");
        } else {
            String finalResult = getResult(dataToCalculate);
            if (!finalResult.equals("Err")) {
                resultTv.setText(finalResult);
            }
        }
    }

    String getResult(String data) {
        try {
            Context context = Context.enter();
            context.setOptimizationLevel(-1);
            Scriptable scriptable = context.initStandardObjects();
            Object result = context.evaluateString(scriptable, data, "Javascript", 1, null);
            if (result instanceof Number) {
                double number = ((Number) result).doubleValue();
                if (number == (long) number) {
                    return Long.toString((long) number);
                }
            }
            return result.toString();
        } catch (Exception e) {
            return "Err";
        }
    }
}
