package com.example.demo.service;

import com.example.demo.model.Medico;
import com.example.demo.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> obtenerTodos() {
        return medicoRepository.findAll();
    }

    public Optional<Medico> obtenerPorId(Long id) {
        return medicoRepository.findById(id);
    }

    public Medico guardar(Medico medico) {
        return medicoRepository.save(medico);
    }

    public Optional<Medico> actualizar(Long id, Medico datos) {

        return medicoRepository.findById(id).map(m -> {

            m.setNombre(datos.getNombre());
            m.setEspecialidad(datos.getEspecialidad());

            return medicoRepository.save(m);

        });

    }

    public boolean eliminar(Long id) {

        if (medicoRepository.existsById(id)) {

            medicoRepository.deleteById(id);

            return true;

        }

        return false;

    }

}