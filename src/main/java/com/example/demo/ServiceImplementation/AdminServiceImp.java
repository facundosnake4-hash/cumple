package com.example.demo.ServiceImplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Admin;
import com.example.demo.model.Invitado;
import com.example.demo.repository.AdminRepository;
import com.example.demo.repository.InvitadoRepository;
import com.example.demo.service.AdminService;


@Service
public class AdminServiceImp implements AdminService {


    @Autowired
    private InvitadoRepository invitadoRepository;

    @Autowired
    private AdminRepository adminRepository;


    @Override
    public List<Invitado> verInvitados() {
        return invitadoRepository.findAll();
    }


    @Override
    public Invitado aprobarInvitado(Long id) {

        Invitado invitado = invitadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invitado no encontrado"));

        invitado.setAprobado(true);

        return invitadoRepository.save(invitado);
    }


    @Override
    public void eliminarInvitado(Long id) {
        invitadoRepository.deleteById(id);
    }


    @Override
    public boolean login(String usuario, String password) {

        Admin admin = adminRepository.findByUsuario(usuario);

        if(admin == null){
            return false;
        }

        return admin.getPassword().equals(password);
    }
}