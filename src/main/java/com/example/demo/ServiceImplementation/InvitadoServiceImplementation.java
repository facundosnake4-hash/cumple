package com.example.demo.ServiceImplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Invitado;
import com.example.demo.repository.InvitadoRepository;
import com.example.demo.service.InvitadoService;

@Service
public class InvitadoServiceImplementation implements InvitadoService {

    @Autowired
    private InvitadoRepository invitadoRepository;


    @Override
    public List<Invitado> listarInvitados() {
        return invitadoRepository.findAll();
    }


    @Override
    public Invitado buscarPorId(Long id) {
        return invitadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invitado no encontrado con id: " + id));
    }


    @Override
    public Invitado guardarInvitado(Invitado invitado) {
        return invitadoRepository.save(invitado);
    }


    @Override
    public Invitado actualizarInvitado(Long id, Invitado invitado) {

        Invitado existente = buscarPorId(id);

        existente.setNombre(invitado.getNombre());
        existente.setApellido(invitado.getApellido());
        existente.setAsistencia(invitado.getAsistencia());
        existente.setAprobado(invitado.getAprobado());
        existente.setRegalo(invitado.getRegalo());
        existente.setMerienda(invitado.getMerienda());

        return invitadoRepository.save(existente);
    }


    @Override
    public void eliminarInvitado(Long id) {
        invitadoRepository.deleteById(id);
    }
}