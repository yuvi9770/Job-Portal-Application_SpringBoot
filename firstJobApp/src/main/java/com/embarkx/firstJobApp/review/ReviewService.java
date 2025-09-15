package com.embarkx.firstJobApp.review;

import com.embarkx.firstJobApp.company.Company;
import com.embarkx.firstJobApp.company.CompanyService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepo;
    private final CompanyService companyService;

    public ReviewService(ReviewRepository reviewRepo, CompanyService companyService) {
        this.reviewRepo = reviewRepo;
        this.companyService = companyService;
    }

    // get/Review
    public List<Review> getAllReviews(Long companyId) {
        return reviewRepo.findByCompanyId(companyId);
    }

    // post/Review
    public boolean addReview(Long companyId, Review rev) {
        Company cmp = companyService.getCompanyById(companyId);
        if(cmp != null) {
            rev.setCompany(cmp);
            reviewRepo.save(rev);
            return  true;
        }
        return false;
    }

    // get/Review/{id}
    public Review getReviewById(Long companyId, Long reviewId) {
        List<Review> reviews = reviewRepo.findByCompanyId(companyId);

        return reviews.stream()
                .filter(review -> review.getId().equals(reviewId))
                .findFirst()
                .orElse(null);
    }

    // delete/Review/{id}
    public boolean deleteReview(Long companyId, Long reviewId) {
        if(companyService.getCompanyById(companyId) != null && reviewRepo.existsById(reviewId)) {
            Review review = reviewRepo.findById(reviewId).orElse(null);
            Company company = review.getCompany();
            company.getReviews().remove(review);
            review.setCompany(null);
            companyService.updateCompanyById(companyId, company);
            reviewRepo.deleteById(reviewId);
            return true;
        }
        return false;
    }

    // put/Review/{id}
    public boolean updateReview(Long companyId, Long reviewId, Review updatedReview) {
        if (companyService.getCompanyById(companyId) != null && reviewRepo.findById(reviewId).isPresent()) {
            updatedReview.setCompany(companyService.getCompanyById(companyId));
            updatedReview.setId(reviewId);
            reviewRepo.save(updatedReview);
            return true;
        }

        return false;
    }
}