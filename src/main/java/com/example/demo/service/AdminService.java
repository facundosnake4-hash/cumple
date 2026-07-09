package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Invitado;

public interface AdminService {

    List<Invitado> verInvitados();

    Invitado aprobarInvitado(Long id);

    void eliminarInvitado(Long id);

    boolean login(String usuario, String password);
}