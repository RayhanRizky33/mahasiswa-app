package id.ac.stis.mahasiswa.controller;

import id.ac.stis.mahasiswa.service.MahasiswaNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MahasiswaNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleMahasiswaNotFound(MahasiswaNotFoundException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/404";
    }
}