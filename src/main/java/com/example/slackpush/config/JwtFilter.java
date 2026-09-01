    package com.example.slackpush.config;

    import com.example.slackpush.service.JwtService;
    import io.jsonwebtoken.JwtException;
    import jakarta.servlet.FilterChain;
    import jakarta.servlet.ServletException;
    import jakarta.servlet.http.HttpServletRequest;
    import jakarta.servlet.http.HttpServletResponse;
    import lombok.RequiredArgsConstructor;
    import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    import org.springframework.security.core.context.SecurityContextHolder;
    import org.springframework.security.core.userdetails.UserDetails;
    import org.springframework.security.core.userdetails.UserDetailsService;
    import org.springframework.stereotype.Service;
    import org.springframework.web.filter.OncePerRequestFilter;

    import java.io.IOException;

    @Service
@RequiredArgsConstructor
    public class JwtFilter extends OncePerRequestFilter {

        private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
            String authHeader=request.getHeader("Authorization");

            if (authHeader==null || !authHeader.startsWith("Bearer " )){
                filterChain.doFilter(request,response);
                return;
            }
            String token=authHeader.substring(7);

            if (token.isEmpty()) filterChain.doFilter(request,response);

            try{
                String username=jwtService.extractUsername(token);
                if (username==null && SecurityContextHolder.getContext().getAuthentication()==null){
                    UserDetails user=userDetailsService.loadUserByUsername(username);
                    if (jwtService.isTokenValid(token,user)){
                        UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());

                    }
                }
            }
            catch(JwtException  | IllegalArgumentException ex){
                SecurityContextHolder.clearContext();


        }
            filterChain.doFilter(request,response);

        }
    }
