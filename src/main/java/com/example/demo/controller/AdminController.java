package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Invitado;
import com.example.demo.service.AdminService;


@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {


    @Autowired
    private AdminService adminService;


    @PostMapping("/login")
    public ResponseEntity<Boolean> login(
            @RequestParam String usuario,
            @RequestParam String password){

        return ResponseEntity.ok(
                adminService.login(usuario, password)
        );
    }


    @GetMapping("/invitados")
    public List<Invitado> verInvitados(){

        return adminService.verInvitados();
    }


    @PutMapping("/aprobar/{id}")
    public ResponseEntity<Invitado> aprobarInvitado(
            @PathVariable Long id){

        return ResponseEntity.ok(
                adminService.aprobarInvitado(id)
        );
    }


    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarInvitado(
            @PathVariable Long id){

        adminService.eliminarInvitado(id);

        return ResponseEntity.noContent().build();
    }
}