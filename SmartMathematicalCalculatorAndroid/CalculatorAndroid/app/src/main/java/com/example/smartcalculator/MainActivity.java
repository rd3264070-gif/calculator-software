package com.example.smartcalculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import android.text.InputType;

import java.util.Locale;

public class MainActivity extends Activity {
    static { System.loadLibrary("smartcalculator"); }

    private native double addNumbers(double a, double b);
    private native double subtractNumbers(double a, double b);
    private native double multiplyNumbers(double a, double b);
    private native double divideNumbers(double a, double b);

    private EditText firstInput, secondInput;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(26, 36, 26, 28);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        scroll.addView(page);

        TextView title = new TextView(this);
        title.setText("SMART MATHEMATICAL\nCALCULATOR");
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        page.addView(title, params());

        TextView version = new TextView(this);
        version.setText("Version: 1.0");
        version.setTextSize(14);
        version.setGravity(Gravity.CENTER);
        version.setPadding(0, 8, 0, 24);
        page.addView(version, params());

        firstInput = input("Enter the First Number");
        page.addView(firstInput, params());
        secondInput = input("Enter the Second Number");
        page.addView(secondInput, params());

        Button calculate = new Button(this);
        calculate.setText("CALCULATE");
        page.addView(calculate, params());

        Button clear = new Button(this);
        clear.setText("CLEAR");
        page.addView(clear, params());

        TextView resultHeading = new TextView(this);
        resultHeading.setText("CALCULATION RESULTS");
        resultHeading.setTextSize(18);
        resultHeading.setTypeface(null, Typeface.BOLD);
        resultHeading.setPadding(0, 24, 0, 12);
        page.addView(resultHeading, params());

        result = new TextView(this);
        result.setText("Your results will appear here.");
        result.setTextSize(18);
        result.setPadding(12, 16, 12, 16);
        page.addView(result, params());

        calculate.setOnClickListener(v -> calculate());
        clear.setOnClickListener(v -> {
            firstInput.setText("");
            secondInput.setText("");
            result.setText("Your results will appear here.");
            firstInput.requestFocus();
        });

        setContentView(scroll);
    }

    private LinearLayout.LayoutParams params() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private EditText input(String hint) {
        EditText edit = new EditText(this);
        edit.setHint(hint);
        edit.setSingleLine(true);
        edit.setInputType(InputType.TYPE_CLASS_NUMBER
                | InputType.TYPE_NUMBER_FLAG_DECIMAL
                | InputType.TYPE_NUMBER_FLAG_SIGNED);
        return edit;
    }

    private void calculate() {
        String one = firstInput.getText().toString().trim();
        String two = secondInput.getText().toString().trim();
        if (one.isEmpty() || two.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double a = Double.parseDouble(one);
            double b = Double.parseDouble(two);
            String output = String.format(Locale.getDefault(),
                    "Addition       = %.2f\nSubtraction    = %.2f\nMultiplication = %.2f",
                    addNumbers(a, b), subtractNumbers(a, b), multiplyNumbers(a, b));
            if (b == 0.0) {
                output += "\nDivision       = Cannot divide by zero";
            } else {
                output += String.format(Locale.getDefault(), "\nDivision       = %.2f", divideNumbers(a, b));
            }
            result.setText(output);
            ((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE))
                    .hideSoftInputFromWindow(secondInput.getWindowToken(), 0);
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }
}
