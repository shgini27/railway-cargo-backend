package com.turkmentranzit.demiryol.security;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.turkmentranzit.demiryol.service.UsersService;
import com.turkmentranzit.demiryol.shared.UserDto;
import com.turkmentranzit.demiryol.ui.model.LoginRequestModel;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;

public class AuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    private final Environment environment;
    private final UsersService usersService;

    @Autowired
    public AuthenticationFilter(
            Environment environment,
            UsersService usersService,
            AuthenticationManager authenticationManager) {

        this.environment = environment;
        this.usersService = usersService;
        super.setAuthenticationManager(authenticationManager);
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(JsonParser.Feature.AUTO_CLOSE_SOURCE, true);

        try {
            LoginRequestModel credentials = objectMapper
                    .readValue(request.getInputStream(), LoginRequestModel.class);

            return getAuthenticationManager().authenticate(
                    new UsernamePasswordAuthenticationToken(
                            credentials.getEmail(),
                            credentials.getPassword(),
                            new ArrayList<>()
                    )
            );

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request,
                                            HttpServletResponse response,
                                            FilterChain chain,
                                            Authentication auth) throws IOException {

        String userName = ((UserDetails) auth.getPrincipal()).getUsername();
        UserDto userDetails = usersService.getUserDetailsByEmail(userName);

        Claims claims = Jwts.claims().setSubject(userDetails.getEmail());
        claims.put("userId", userDetails.getUserId());
        claims.put("roles", userDetails.getRoles());

        String token = Jwts.builder()
                //.setSubject(userDetails.getUserId())
                .setClaims(claims)
                //.setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + Long.parseLong(Objects.requireNonNull(environment.getProperty("token.expiration_time")))))
                .signWith(SignatureAlgorithm.HS512, Objects.requireNonNull(environment.getProperty("token.secret")).getBytes())
                .compact();

        response.addHeader("token", token);
        response.addHeader("userId", userDetails.getUserId());

        response.getWriter().write(token);
        response.getWriter().flush();
        response.getWriter().close();

        response.setStatus(HttpStatus.SC_OK);
    }

    @Override
    protected void unsuccessfulAuthentication(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException failed) throws IOException, ServletException {
        logger.warn("AUTHENTICATION: " + failed.getMessage());

        //response.addHeader("ErrorMessage", failed.getMessage());


        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpStatus.SC_FORBIDDEN);

        String res = "{\n" +
                "                \"errorCode\":" + HttpStatus.SC_FORBIDDEN + ",\n" +
                "                \"error\":" + true + ",\n" +
                "                \"errorMessage\":\"" + failed.getMessage() + "\",\n" +
                "                \"timestamp\":\"" + LocalDateTime.now() + "\"\n" +
                "                }";

        response.getWriter().write(res);
        response.getWriter().flush();
        response.getWriter().close();

        //super.unsuccessfulAuthentication(request, response, failed);
    }
}
