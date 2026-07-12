package com.example.calculatorassignment;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView display;
    double firstNumber = 0;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.txtDisplay);

        int[] numberButtons = {
                R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,
                R.id.btn5,R.id.btn6,R.id.btn7,R.id.btn8,R.id.btn9
        };

        for (int id : numberButtons) {
            Button btn = findViewById(id);
            btn.setOnClickListener(v -> {
                String current = display.getText().toString();
                if(current.equals("0"))
                    display.setText(btn.getText());
                else
                    display.append(btn.getText());
            });
        }

        findViewById(R.id.btnAdd).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> setOperator("/"));

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            display.setText("0");
            firstNumber = 0;
            operator = "";
        });

        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            double secondNumber = Double.parseDouble(display.getText().toString());
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if(secondNumber != 0)
                        result = firstNumber / secondNumber;
                    break;
            }

            display.setText(String.valueOf(result));
        });
    }

    private void setOperator(String op){
        firstNumber = Double.parseDouble(display.getText().toString());
        operator = op;
        display.setText("0");
    }
}