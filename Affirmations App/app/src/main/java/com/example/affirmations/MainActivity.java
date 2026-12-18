package com.example.affirmations;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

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

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Affirmation> list = new ArrayList<>();
        list.add(new Affirmation("I am strong.", R.drawable.image_1));
        list.add(new Affirmation("I believe in myself.", R.drawable.image_2));
        list.add(new Affirmation("I am enough.", R.drawable.image_3));
        list.add(new Affirmation("I am getting better every day.", R.drawable.image_4));
        list.add(new Affirmation("I am in charge of my own happiness.", R.drawable.image_5));
        list.add(new Affirmation("I can do hard things.", R.drawable.image_6));
        list.add(new Affirmation("I am worthy of love.", R.drawable.image_7));
        list.add(new Affirmation("I am capable of achieving my goals.", R.drawable.image_8));
        list.add(new Affirmation("I am grateful for everything I have.", R.drawable.image_9));
        list.add(new Affirmation("I am growing and learning every day.", R.drawable.image_10));

        AffirmationAdapter adapter = new AffirmationAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}