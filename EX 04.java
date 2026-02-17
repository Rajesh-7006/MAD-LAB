package com.example.ex04;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText e1, e2;
    Button b1, b2, b3;
    SQLiteDatabase db;
    Cursor c;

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


        e1 = findViewById(R.id.editTextText);
        e2 = findViewById(R.id.editTextText2);

        b1 = findViewById(R.id.button); // Insert
        b2 = findViewById(R.id.button2); // First
        b3 = findViewById(R.id.button3); // Next
	db = openOrCreateDatabase("Student", Context.MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS nametb(name TEXT, place TEXT)");

        refreshCursor();

        // INSERT
        b1.setOnClickListener(v -> {
            db.execSQL("INSERT INTO nametb VALUES('" +
                    e1.getText().toString() + "','" +
                    e2.getText().toString() + "')");
            Toast.makeText(this, "Insert Success", Toast.LENGTH_SHORT).show();
            refreshCursor();
        });
        // DELETE
        b2.setOnClickListener(v -> {
            db.execSQL("DELETE FROM nametb WHERE place='" +
                    e2.getText().toString() + "'");
            Toast.makeText(this, "Delete Success", Toast.LENGTH_SHORT).show();
            refreshCursor();
        });

        // VIEW ALL
        b3.setOnClickListener(v -> {
            Cursor data = db.rawQuery("SELECT * FROM nametb", null);
            if (data.getCount() == 0) {
                showDialog("Error", "No Data Found");
                return;
            }

            StringBuilder sb = new StringBuilder();
 

                         while (data.moveToNext()) {
  sb.append("Name : ").append(data.getString(0)).append("\n");
                sb.append("Place : ").append(data.getString(1)).append("\n\n");
            }
            showDialog("Student Details", sb.toString());
        });
    }
    private void refreshCursor() {
        c = db.rawQuery("SELECT * FROM nametb", null);
    }
    private void openNextActivity(String name, String place) {
        Intent i = new Intent(this, MainActivity2.class);
        i.putExtra("na", name);
        i.putExtra("pl", place);
        startActivity(i);
    }
    private void showDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.show();
    }
}
	






