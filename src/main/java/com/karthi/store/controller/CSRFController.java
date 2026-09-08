package com.karthi.store.controller;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/csrf")
public class CSRFController {

    @GetMapping
    public CsrfToken getCSRF(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_csrf");
    }
}
