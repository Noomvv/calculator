package com.vladimir.sep24;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editText, editText2;
    TextView textView;
    Button button, button2, button3, button4, button5;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editText = findViewById(R.id.editTextNumber);
        editText2 = findViewById(R.id.editTextNumber2);
        textView = findViewById(R.id.textView);
        button = findViewById(R.id.button);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);


        button.setOnClickListener(view -> calculate ('+'));
        button2.setOnClickListener(view -> calculate ('-'));
        button3.setOnClickListener(view -> calculate ('*'));
        button4.setOnClickListener(view -> calculate ('/'));
        button5.setOnClickListener(view -> calculate ('='));


    }

    private void calculate(char c) {
        String n1 = editText.getText().toString();
        String n2 = editText2.getText().toString();


    double d1 = Double.parseDouble(n1);
    double d2 = Double.parseDouble(n2);
    double result = 0;

    switch(c){
        case '+': result = d1 + d2; break;
        case '-': result = d1 - d2; break;
        case '*': result = d1 * d2; break;
        case '/': result = d1 / d2; break;
    }
        textView.setText("Result = " + result);

}}