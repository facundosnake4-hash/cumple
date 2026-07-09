package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Invitado;

public interface InvitadoRepository extends JpaRepository<Invitado, Long> {

}