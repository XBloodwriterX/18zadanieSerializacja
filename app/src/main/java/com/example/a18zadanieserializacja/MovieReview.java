package com.example.a18zadanieserializacja;

import java.io.Serializable;
import java.util.List;

public class MovieReview implements Serializable {
    private final String reviewerName;
    private final char category;
    private final float rating;
    private final List<String> aspects;
    private final boolean recommended;

    public MovieReview(String reviewerName, char category, float rating, List<String> aspects, boolean recommended) {
        this.reviewerName = reviewerName;
        this.category = category;
        this.rating = rating;
        this.aspects = aspects;
        this.recommended = recommended;
    }

    public String getReviewerName() {
        return reviewerName;
    }
    public char getCategory() {
        return category;
    }
    public float getRating() {
        return rating;
    }
    public List<String> getAspects() {
        return aspects;
    }
    public boolean isRecommended() {
        return recommended;
    }

    @Override
    public String toString() {
        return "MovieReview{" +
            "reviewerName='" + reviewerName + '\'' +
            ", category=" + category +
            ", rating=" + rating +
            ", aspects=" + aspects +
            ", recommended=" + recommended +
            '}';
    }
}
