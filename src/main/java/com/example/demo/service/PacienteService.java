package com.example.demo.service;

import com.example.demo.model.Paciente;
import com.example.demo.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> obtenerTodos() {
        return pacienteRepository.findAll();
    }

    public Optional<Paciente> obtenerPorId(Long id) {
        return pacienteRepository.findById(id);
    }

    public Paciente guardar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public Optional<Paciente> actualizar(Long id, Paciente datos) {

        return pacienteRepository.findById(id).map(p -> {

            p.setNombre(datos.getNombre());
            p.setCedula(datos.getCedula());
            p.setEdad(datos.getEdad());

            return pacienteRepository.save(p);

        });

    }

    public boolean eliminar(Long id) {

        if (pacienteRepository.existsById(id)) {

            pacienteRepository.deleteById(id);

            return true;

        }

        return false;

    }

}