package com.example.courseslist;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.courseslist.databinding.ActivityMainBinding;

import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    public static ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(mainBinding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayList<Course> courseList = new ArrayList<>();
        courseList.add(new Course(R.drawable.course_architecture, "Architecture", 58));
        courseList.add(new Course(R.drawable.course_biology, "Biology", 120));
        courseList.add(new Course(R.drawable.course_business, "Business", 78));
        courseList.add(new Course(R.drawable.course_culinary, "Culinary", 118));
        courseList.add(new Course(R.drawable.course_design, "Design", 423));
        courseList.add(new Course(R.drawable.course_fashion, "Fashion", 92));
        courseList.add(new Course(R.drawable.course_film, "Film", 165));
        courseList.add(new Course(R.drawable.course_gaming, "Gaming", 164));
        courseList.add(new Course(R.drawable.course_law, "Law", 44));
        courseList.add(new Course(R.drawable.course_lifestyle, "Lifestyle", 305));
        courseList.add(new Course(R.drawable.course_music, "Music", 212));
        courseList.add(new Course(R.drawable.course_technology, "Technology", 340));

        CourseAdapter adapter = new CourseAdapter(this, courseList);
        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
    }
}
