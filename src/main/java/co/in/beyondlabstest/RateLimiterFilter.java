package co.in.beyondlabstest;


import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;


@Component
public class RateLimiterFilter implements Filter {

    private static final int MaxRequestPerMinute = 20;
    private final Map<String, AtomicInteger> requestCount = new ConcurrentHashMap<>();


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest)  servletRequest;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
        String ip = httpServletRequest.getRemoteAddr();
        requestCount.putIfAbsent(ip, new AtomicInteger());
        int count = requestCount.get(ip).incrementAndGet();
        if (count > MaxRequestPerMinute) {
            httpServletResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
            httpServletResponse.getWriter().write("Too many requests. Please try again later.");
            return;
        }

        filterChain.doFilter(servletRequest, servletResponse);
    }
}
