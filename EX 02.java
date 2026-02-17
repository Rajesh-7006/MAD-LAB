MainActivity
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    EditText e1;
    Button b1;
    Spinner s1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
            e1=findViewById(R.id.txt_e);
            b1=findViewById(R.id.btn);
            s1=findViewById(R.id.spinner);
            b1.setOnClickListener(new View.OnClickListener(){
                public void onClick(View v){
                    Bundle b=new Bundle();
                    Intent i=new Intent(MainActivity.this,MainActivity2.class);                 b.putString("name",e1.getText().toString());                  b.putString("dept",s1.getSelectedItem().toString());
                    i.putExtras(b);
                    startActivity(i);
                }
            });

        }
    }	MainActivity 2 : 
package com.example.ex02;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        TextView t1,t2;
        t1=findViewById(R.id.txt_01);
        t2=findViewById(R.id.txt_02);
        Bundle b=getIntent().getExtras();
        t1.setText(b.getString("name"));
        t2.setText(b.getString("dept"));
        Button b1=findViewById(R.id.btn_b);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity.class);
                startActivity(i);
            }
        });
    }
}

String: 
<resources>
    <string name="app_name">EX 02</string>
    <string-array name="dept">
        <item>CSE</item>
        <item>IT</item>
    </string-array>
</resources>
