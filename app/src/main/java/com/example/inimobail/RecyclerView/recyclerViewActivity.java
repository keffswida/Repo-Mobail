package com.example.inimobail.RecyclerView;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inimobail.R;

import java.util.ArrayList;
import java.util.List;

public class recyclerViewActivity extends AppCompatActivity {

    List<String> listOfLLM = new ArrayList<>();
    recyclerViewAdapter recyclerViewAdapter;
    RecyclerView recyc1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_recycler_view);

        recyc1 = findViewById(R.id.recyc1);
        listOfLLM.add("ChatGPT");
        listOfLLM.add("Claude");
        listOfLLM.add("Gemini");

        recyclerViewAdapter = new recyclerViewAdapter(listOfLLM);
        recyc1.setLayoutManager(new LinearLayoutManager(this));
        recyc1.setAdapter(recyclerViewAdapter);
    }
}