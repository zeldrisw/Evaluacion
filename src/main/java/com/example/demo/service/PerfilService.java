package com.example.demo.service;

import com.example.demo.model.Perfil;
import com.example.demo.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository perfilRepository;

    public List<Perfil> obtenerTodos() {
        return perfilRepository.findAll();
    }

    public Optional<Perfil> obtenerPorId(Long id) {
        return perfilRepository.findById(id);
    }

    public Perfil guardar(Perfil perfil) {
        return perfilRepository.save(perfil);
    }

    public Optional<Perfil> actualizar(Long id, Perfil datos) {

        return perfilRepository.findById(id).map(p -> {

            p.setTelefono(datos.getTelefono());
            p.setCorreo(datos.getCorreo());
            p.setDireccion(datos.getDireccion());

            return perfilRepository.save(p);

        });

    }

    public boolean eliminar(Long id) {

        if (perfilRepository.existsById(id)) {

            perfilRepository.deleteById(id);

            return true;

        }

        return false;

    }

}