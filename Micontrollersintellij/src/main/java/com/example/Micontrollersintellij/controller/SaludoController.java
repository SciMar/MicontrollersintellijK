package com.example.Micontrollersintellij.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
//@RequestMapping(&quot;/MiProyecto&quot;)
public class SaludoController {
//mi index Endopoint
    @RequestMapping("/")
    public String index() {
        return "index"; // Spring busca index.html en /templates
    }
// mi primer Endopoint - ruta1
    @ResponseBody
    @GetMapping("/Saludo")
    public String holaMundo() {
        return "Hola Mundo!";
    }
// mi segundo Endopoint - ruta2
    @ResponseBody
    @GetMapping("/SaludoNombre/{nombre}/{edad}")
    public String holaMundoNombre(@PathVariable String nombre,
                                  @PathVariable int edad) {
        return "Bienvenido " + nombre + " Tu edad es: " + edad;
    }
}