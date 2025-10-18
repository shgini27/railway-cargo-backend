package com.turkmentranzit.demiryol.security;

import com.turkmentranzit.demiryol.data.UserEntity;
import com.turkmentranzit.demiryol.service.UsersService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

public class AuthorizationFilter extends BasicAuthenticationFilter {

    private final Environment environment;
    private final UsersService usersService;

    public AuthorizationFilter(AuthenticationManager authManager, Environment environment, UsersService usersService) {
        super(authManager);
        this.environment = environment;
        this.usersService = usersService;
    }


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain) throws IOException, ServletException {

        String authorizationHeader = request.getHeader(environment.getProperty("authorization.token.header.name"));

        if (authorizationHeader == null || !authorizationHeader.startsWith(Objects.requireNonNull(environment.getProperty("authorization.token.header.prefix")))) {
            chain.doFilter(request, response);
            return;
        }

        UsernamePasswordAuthenticationToken authentication = getAuthentication(request);

        if(authentication == null){
            chain.doFilter(request, response);
            return;
        }


        SecurityContextHolder.getContext().setAuthentication(authentication);

        chain.doFilter(request, response);
    }

    private UsernamePasswordAuthenticationToken getAuthentication(HttpServletRequest req) {
        String authorizationHeader = req.getHeader(environment.getProperty("authorization.token.header.name"));

        if (authorizationHeader == null) {
            return null;
        }

        String token = authorizationHeader.replace(Objects.requireNonNull(environment.getProperty("authorization.token.header.prefix")), "").trim();

        try {
            Claims body = Jwts.parser()
                    .setSigningKey(Objects.requireNonNull(environment.getProperty("token.secret")).getBytes())
                    .parseClaimsJws(token)
                    .getBody();

            UserDetails user = usersService.loadUserByUsername(body.getSubject());
            UserEntity userEntity = (UserEntity) user;
            userEntity.setToken(token);

            if (user.getUsername() == null) {
                return null;
            }

            return new UsernamePasswordAuthenticationToken(userEntity, token, user.getAuthorities());
        } catch (UsernameNotFoundException | JwtException | ClassCastException e) {
            return null;
        }
    }
}
