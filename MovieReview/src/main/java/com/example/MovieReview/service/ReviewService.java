package com.example.MovieReview.service;

import com.example.MovieReview.model.Movie;
import com.example.MovieReview.model.Review;
import com.example.MovieReview.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class ReviewService
{
    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private ReviewRepository reviewRepository;

    public Review createReview(String reviewbody, String imdbId)
    {
        Review review= new Review(reviewbody);
        reviewRepository.insert(review);

        mongoTemplate.update(Movie.class)
                .matching(Criteria.where("imdbId").is(imdbId))
                .apply(new Update().push("reviewIds").value(reviewbody))
                .first();
        return review;

    }
}
