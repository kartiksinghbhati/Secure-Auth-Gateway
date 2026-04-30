package com.kartik.bhati.secure.auth.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import static com.kartik.bhati.secure.auth.constants.CommonContants.REQUEST_UUID;

@Component
public class RequestIdFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        if (StringUtils.isEmpty(request.getHeader(REQUEST_UUID))) {
            MDC.put(REQUEST_UUID, UUID.randomUUID().toString());
        } else {
            MDC.put(REQUEST_UUID, request.getHeader(REQUEST_UUID));
        }

        filterChain.doFilter(request, response);
    }
}
