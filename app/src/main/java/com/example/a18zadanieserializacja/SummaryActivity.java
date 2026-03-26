package com.example.a18zadanieserializacja;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.Serializable;
import java.util.List;

public class SummaryActivity extends AppCompatActivity {

    @SuppressLint("DefaultLocale")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        Intent intent = getIntent();
        if (intent == null)
            return;
        MovieReview review = (MovieReview) intent.getSerializableExtra("review");
        if (review == null)
            return;

        // --- Reviewer name ---
        ((TextView)findViewById(R.id.tvReviewerName))
            .setText(String.format("Podpis: %s", review.getReviewerName()));

        // --- Category ---
        String category;
        switch (review.getCategory()) {
            case 'A':
                category = "Akcja";
                break;

            case 'K':
                category = "Komedia";
                break;

            case 'D':
                category = "Dramat";
                break;

            case 'S':
                category = "Sci-Fi";
                break;

            default:
                category = "(Brak kategorii)";
                break;
        }
        ((TextView)findViewById(R.id.tvCategory))
            .setText(String.format("Kategoria: %s", category));

        // --- Rating ---
        final float rating = review.getRating();
        final String pluralRating = rating == 1.0 ? "gwiazdka" : (rating < 5.0 ? "gwiazdki" : "gwiazdek");
        ((TextView)findViewById(R.id.tvRating))
            .setText(String.format("Ocena: %.1f %s", rating, pluralRating));

        // -- Aspects ---
        final List<String> aspects = review.getAspects();
        ((TextView)findViewById(R.id.tvAspects))
            .setText(String.format("Film był: %s",
                aspects.isEmpty() ? "(Brak informacji)" : String.join(", ", aspects)));

        // --- Recommend ---
        ((TextView)findViewById(R.id.tvRecomend))
            .setText(String.format("Polecono znajomym: %s",
                review.isRecommended() ? "Tak" : "Nie"));
    }
}