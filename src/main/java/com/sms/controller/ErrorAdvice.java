package com.sms.controller;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.NoSuchElementException;

@ControllerAdvice
public class ErrorAdvice {
    @ExceptionHandler(NoSuchElementException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
    String missing(NoSuchElementException e, Model model) { model.addAttribute("message", e.getMessage()); return "error"; }

    @ExceptionHandler({IllegalArgumentException.class, DataIntegrityViolationException.class}) @ResponseStatus(HttpStatus.BAD_REQUEST)
    String invalid(Exception e, Model model) {
        model.addAttribute("message", e instanceof DataIntegrityViolationException ? "That record conflicts with existing data" : e.getMessage());
        return "error";
    }
}
