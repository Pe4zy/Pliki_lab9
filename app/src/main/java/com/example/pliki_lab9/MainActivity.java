package com.example.pliki_lab9;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    TextView textView;

    Button btnCreate;
    Button btnRead;
    Button btnDelete;

    String fileName = "mojplik.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        textView = findViewById(R.id.textView);

        btnCreate = findViewById(R.id.btnCreate);
        btnRead = findViewById(R.id.btnRead);
        btnDelete = findViewById(R.id.btnDelete);

        btnCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createFile();
            }
        });

        btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                readFile();
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteFileCustom();
            }
        });
    }

    private void createFile() {

        String text = editText.getText().toString();

        try {

            
            FileOutputStream fos =
                    openFileOutput(fileName, Context.MODE_PRIVATE);


            fos.write(text.getBytes());


            fos.close();

            Toast.makeText(this,
                    "Plik zapisany",
                    Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void readFile() {

        try {


            FileInputStream fis = openFileInput(fileName);


            int i;
            StringBuilder sb = new StringBuilder();

            while ((i = fis.read()) != -1) {
                sb.append((char) i);
            }


            fis.close();

            textView.setText(sb.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteFileCustom() {


        deleteFile(fileName);


        Toast.makeText(this,
                "Plik usunięty",
                Toast.LENGTH_SHORT).show();

        textView.setText("");
    }
}