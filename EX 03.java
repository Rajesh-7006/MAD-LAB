package com.example.ex03;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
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
        setContentView(R.layout.activity_main);       ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Bitmap bg=Bitmap.createBitmap(720,1280,Bitmap.Config.ARGB_8888);
        ImageView i=(ImageView)findViewById(R.id.imageView);
        Button b=(Button)findViewById(R.id.button);
        Canvas c=new Canvas(bg);
        Paint p=new Paint();
        i.setImageBitmap(bg);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                p.setColor(Color.RED);
                p.setTextSize(35);
                c.drawText("Rectangle", 150, 350, p);
                c.drawRect(150, 150, 300, 300, p);
                p.setColor(Color.BLUE);
	                                c.drawLine(150,150,225,75,p);
c.drawLine(225,75,300,150,p);
            }
        });
    }
}
