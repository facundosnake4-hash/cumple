package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Invitado;
import com.example.demo.service.InvitadoService;

@RestController
@RequestMapping("/invitados")
@CrossOrigin(origins = "*")
public class InvitadoController {

    @Autowired
    private InvitadoService invitadoService;


    @GetMapping
    public List<Invitado> listarInvitados() {
        return invitadoService.listarInvitados();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Invitado> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(invitadoService.buscarPorId(id));
    }


    @PostMapping
    public ResponseEntity<Invitado> guardarInvitado(@RequestBody Invitado invitado) {
        return ResponseEntity.ok(invitadoService.guardarInvitado(invitado));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Invitado> actualizarInvitado(
            @PathVariable Long id,
            @RequestBody Invitado invitado) {

        return ResponseEntity.ok(
                invitadoService.actualizarInvitado(id, invitado)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarInvitado(@PathVariable Long id) {

        invitadoService.eliminarInvitado(id);

        return ResponseEntity.noContent().build();
    }
}