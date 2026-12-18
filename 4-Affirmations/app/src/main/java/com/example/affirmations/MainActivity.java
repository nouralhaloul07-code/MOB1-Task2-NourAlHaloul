package com.example.affirmations;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.affirmations.databinding.ActivityMainBinding;

import androidx.recyclerview.widget.LinearLayoutManager;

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

        ArrayList<Affirmation> affirmationList = new ArrayList<>();
        affirmationList.add(new Affirmation(R.drawable.affirmation_1, "I am strong"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_2, "I believe in myself"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_3, "Each day is a new opportunity to grow"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_4, "Every challenge is an opportunity"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_5, "I have so much to be grateful for"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_6, "Good things are always coming into my life"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_7, "New opportunities await me at every turn"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_8, "I have the courage to follow my heart"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_9, "Things will unfold at precisely the right time"));
        affirmationList.add(new Affirmation(R.drawable.affirmation_10, "I will be present in all the moments that this day brings"));

        AffirmationAdapter adapter = new AffirmationAdapter(this, affirmationList);
        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
