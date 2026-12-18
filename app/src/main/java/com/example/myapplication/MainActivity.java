package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listViewPrezenty;
    ArrayList<String> prezenty;
    ArrayAdapter<String> arrayAdapterPrezent; //Musi być tego samego typu co ArrayList
    EditText editTextPrezenty;
    Button DodajButton;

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
        editTextPrezenty = findViewById(R.id.editTextPrezent);
        DodajButton = findViewById(R.id.Button);
        prezenty = new ArrayList<>();
        prezenty.add("Klocki");
        prezenty.add("Perfumy");
        prezenty.add("Skarpety");

        arrayAdapterPrezent = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, prezenty); //łączy wszystkie elementy ArrayList z ViewList
        listViewPrezenty = findViewById(R.id.ListViewPrezenty);
        listViewPrezenty.setAdapter(arrayAdapterPrezent);

        DodajButton.setOnClickListener(view -> {
            String prezent = editTextPrezenty.getText().toString();
            prezenty.add(prezent);
            arrayAdapterPrezent.notifyDataSetChanged();

        });

        //Przy kliknięciu elementu listy
        listViewPrezenty.setOnItemClickListener(new AdapterView.OnItemClickListener() { //pierwsze co podpowiada

            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                view.setBackgroundColor(Color.YELLOW);
                prezenty.remove(i);
                arrayAdapterPrezent.notifyDataSetChanged(); //odświeżanie list
            }

        });
    }
}