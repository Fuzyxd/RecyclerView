package com.example.recyclerview;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<ItemData> itemValues;
    private RecyclerView recyclerView;
    private ItemAdapter itemAdapter;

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

        recyclerView = findViewById(R.id.RecyclerView);
        itemValues = new ArrayList<>();

        for (int i = 0; i <= 10; i++) {
            ItemData item = new ItemData();
            item.itemTitle = "Title Data -" + i;
            item.itemSubtitle = "Subtitle Data -" + i;
            itemValues.add(item);
        }
        
        itemAdapter = new ItemAdapter(this, itemValues);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(itemAdapter);
    }
    public void addData(View view) {
        ItemData item = new ItemData();
        item.itemTitle = "Title Data -" + itemValues.size();
        item.itemSubtitle = "Subtitle Data -" + itemValues.size();
        itemValues.add(item);
        itemAdapter.notifyDataSetChanged();

    }
}
