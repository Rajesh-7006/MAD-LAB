package com.example.app1;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        EditText e1;
        TextView t1;
        Button b1;
        Button b2;
        Button b3;
        Button b4;
        e1=findViewById(R.id.e1);
        t1=findViewById(R.id.t1);
        b1=findViewById(R.id.b1);
        b2=findViewById(R.id.redbtn);
        b3=findViewById(R.id.ifnt);
        b4=findViewById(R.id.dfnt);
        b1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                t1.setText(e1.getText().toString());
                t1.setTextColor(Color.BLUE);
                t1.setTextSize(50);
            }

        });
        b2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) (t1.setTextColor(Color.GREEN);
            }
        });
        b3.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {

                t1.setTextSize(150);
            }
        });
        b4.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {

                t1.setTextSize(100);
            }
        });
    }
}

