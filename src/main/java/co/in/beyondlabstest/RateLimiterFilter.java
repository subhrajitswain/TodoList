package co.in.beyondlabstest;


import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;


@Component
public class RateLimiterFilter implements Filter {

    private static final int MaxRequestPerMinute = 20;
    private final Map<String, RequestBucket> requestCount = new ConcurrentHashMap<>();


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;

        String ip = httpServletRequest.getRemoteAddr();
        RequestBucket bucket = requestCount.computeIfAbsent(ip, k -> new RequestBucket());

        long now = System.currentTimeMillis();
        long elapsed = now - bucket.timestamp;

        if (elapsed > 60_000) {
            bucket.timestamp = now;
            bucket.count = 0;
        }
        bucket.count++;

        if (bucket.count > MaxRequestPerMinute) {
            httpServletResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
            httpServletResponse.getWriter().write("Too many requests. Please try again later.");
            return;
        }

        filterChain.doFilter(servletRequest, servletResponse);
    }

    private static class RequestBucket {
        long timestamp = System.currentTimeMillis();
        int count = 0;
    }
}
