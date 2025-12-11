package co.in.beyondlabstest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BeyondLabsTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeyondLabsTestApplication.class, args);
    }

    @Bean
    public FilterRegistrationBean<RateLimiterFilter> rateLimitingFilter() {
        FilterRegistrationBean<RateLimiterFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new RateLimiterFilter());
        registration.addUrlPatterns("/api/*");
        return registration;
    }
}