package com.example.courseslistapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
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
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Course> courses = new ArrayList<>();
        courses.add(new Course("Architecture", 58, R.drawable.image_1));
        courses.add(new Course("Automotive", 30, R.drawable.image_2));
        courses.add(new Course("Biology", 90, R.drawable.image_3));
        courses.add(new Course("Crafts", 121, R.drawable.image_4));
        courses.add(new Course("Business", 78, R.drawable.image_5));
        courses.add(new Course("Culinary", 118, R.drawable.image_6));
        courses.add(new Course("Design", 423, R.drawable.image_7));
        courses.add(new Course("Ecology", 28, R.drawable.image_8));
        courses.add(new Course("Engineering", 67, R.drawable.image_9));
        courses.add(new Course("Fashion", 92, R.drawable.image_10));

        CourseAdapter adapter = new CourseAdapter(courses);
        recyclerView.setAdapter(adapter);
    }
}