package com.example.a18zadanieserializacja;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class MainActivity extends AppCompatActivity {

    EditText etReviewerName = findViewById(R.id.etReviewerName);
    RadioGroup rgCategory = findViewById(R.id.rgCategory);
    TextView tvCategoryError = findViewById(R.id.tvCategoryError);
    RatingBar ratingBar = findViewById(R.id.ratingBar);
    TextView tvRatingError = findViewById(R.id.tvRatingError);
    CheckBox cbFunny = findViewById(R.id.cbFunny);
    CheckBox cbEngaging = findViewById(R.id.cbEngaging);
    CheckBox cbWellShot = findViewById(R.id.cbWellShot);
    CheckBox cbEmotional = findViewById(R.id.cbEmotional);
    @SuppressLint("UseSwitchCompatOrMaterialCode")
    Switch swRecomend = findViewById(R.id.swRecomend);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        findViewById(R.id.btnSubmit).setOnClickListener(v -> {
            SharedPreferences prefs = getPreferences(MODE_PRIVATE);
            boolean sendReview = true;

            // --- Reviewer name ---
            final String reviewerName = prefs.getString("reviewerName",
                etReviewerName.getText().toString());
            if (reviewerName.isEmpty()) {
                etReviewerName.setError("To pole musi być wypełnione");
                sendReview = false;
            }

            // --- Category ---
            final int selectedCategoryButton = prefs.getInt("categoryButtonId",
                rgCategory.getCheckedRadioButtonId());
            if (selectedCategoryButton == -1) {
                tvCategoryError.setText("Kategoria musi być zaznaczona");
                sendReview = false;
            } else {
                tvCategoryError.setText("");
                rgCategory.check(selectedCategoryButton);
            }

            // --- Rating ---
            final float rating = ratingBar.getRating();
            if (rating < 1.0) {
                tvRatingError.setText("Ocena musi być przynajmniej 1");
                sendReview = false;
            } else {
                tvRatingError.setText("");
            }

            // --- Aspects ---
            List<String> aspects = new ArrayList<>();
            if (cbFunny.isChecked()) {
                aspects.add("zabawny");
            }
            if (cbEngaging.isChecked()) {
                aspects.add("wciągający");
            }
            if (cbWellShot.isChecked()) {
                aspects.add("dobrze nakręcony");
            }
            if (cbEmotional.isChecked()) {
                aspects.add("emocjonujący");
            }

            if (sendReview) {
                Intent intent = new Intent(this, SummaryActivity.class);
                intent.putExtra(
                    "review",
                    new MovieReview(
                        reviewerName,
                        ((RadioButton) findViewById(selectedCategoryButton))
                            .getText()
                            .toString().charAt(0),
                        rating,
                        aspects,
                        swRecomend.isChecked()));
                startActivity(intent);
            }
        });

        findViewById(R.id.btnReset).setOnClickListener(v -> {
            etReviewerName.setText("");
            rgCategory.clearCheck();
            tvCategoryError.setText("");
            ratingBar.setRating(0.0f);
            tvRatingError.setText("");
            cbFunny.setChecked(false);
            cbEngaging.setChecked(false);
            cbWellShot.setChecked(false);
            cbEmotional.setChecked(false);
            swRecomend.setChecked(false);
        });

        findViewById(R.id.btnExit).setOnClickListener(v -> {
            finish();
            System.exit(0);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        SharedPreferences prefs = getPreferences(MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.putString("reviewerName", etReviewerName.getText().toString());
        final int selectedCategoryButton = rgCategory.getCheckedRadioButtonId();
        if (selectedCategoryButton != -1) {
            editor.putInt("categoryButtonId", selectedCategoryButton);
        }
        final float rating = ratingBar.getRating();
        if (rating >= 1.0) {
            editor.putFloat("rating", rating);
        }
        editor.putBoolean("funny", cbFunny.isChecked());
        editor.putBoolean("engaging", cbEngaging.isChecked());
        editor.putBoolean("wellShot", cbWellShot.isChecked());
        editor.putBoolean("emotional", cbEmotional.isChecked());
        editor.putBoolean("recommend", swRecomend.isChecked());

        editor.apply();

    }
}