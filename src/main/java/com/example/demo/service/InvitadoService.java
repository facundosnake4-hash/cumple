package com.example.demo.service;

import java.util.List;
import com.example.demo.model.Invitado;

public interface InvitadoService {

    List<Invitado> listarInvitados();

    Invitado buscarPorId(Long id);

    Invitado guardarInvitado(Invitado invitado);

    Invitado actualizarInvitado(Long id, Invitado invitado);

    void eliminarInvitado(Long id);
}