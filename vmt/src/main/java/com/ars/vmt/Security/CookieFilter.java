/**
 * 11/30/2026 Class created.
 */

package com.ars.vmt.Security;

import com.ars.vmt.Controllers.MappingConfig;
import com.ars.vmt.DTO.ServiceDTO.CookieServiceResult;
import com.ars.vmt.Services.CookieService;
import com.ars.vmt.Services.SecurityUtility;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class CookieFilter extends OncePerRequestFilter {

    private final CookieService cookieService;

    private static final Logger logger =  LoggerFactory.getLogger(CookieFilter.class);

    public CookieFilter(CookieService cookieService) {
        this.cookieService = cookieService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        logger.debug("CookieFilter.doFilterInternal");

        boolean allowedRequest = false;

        String servletPath = request.getServletPath();

        if (servletPath.equals(MappingConfig.REGISTER_URL) ||
                servletPath.equals(MappingConfig.LOGIN_URL)) {
            allowedRequest = true;
        } else {
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    String name = cookie.getName();
                    if (name.equals(CookieService.COOKIE_NAME) && cookie.getValue() != null) {
                        CookieServiceResult cookieServiceResult = cookieService.validateCookie(cookie.getValue());
                        if (cookieServiceResult.getIsValid()) {
                            request.setAttribute(SecurityUtility.COOKIE_USER_ID, cookieServiceResult.getUserId());
                            allowedRequest = true;
                            break;
                        }
                    }
                }
            }
        }

        if (allowedRequest) {
            filterChain.doFilter(request, response);
        } else {
            logger.error("Unauthorized request");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }

}
