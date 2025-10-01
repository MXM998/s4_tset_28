package com.example.s4_tset_28;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextClock;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView l1;

    Button bb;

    TextClock mohmad ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            ints();

            return insets;
        });
    }

    void ints()
    {

        l1 = findViewById(R.id.zina);
        bb = findViewById(R.id.go);

        bb.setOnClickListener(view ->edit_hello() );
        mohmad= findViewById(R.id.textClock);
    }
    void edit_hello()
    {
        String jjjj=  mohmad.getText().toString();
        l1.setText(jjjj);
    }

    public void test1(View f)
    {
        l1.setText("mxm");
    }

}