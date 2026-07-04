package com.example.demo.service;

import com.example.demo.model.Consulta;
import com.example.demo.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    public List<Consulta> obtenerTodos() {
        return consultaRepository.findAll();
    }

    public Optional<Consulta> obtenerPorId(Long id) {
        return consultaRepository.findById(id);
    }

    public Consulta guardar(Consulta consulta) {
        return consultaRepository.save(consulta);
    }

    public Optional<Consulta> actualizar(Long id, Consulta datos) {

        return consultaRepository.findById(id).map(c -> {

            c.setFecha(datos.getFecha());
            c.setDiagnostico(datos.getDiagnostico());

            return consultaRepository.save(c);

        });

    }

    public boolean eliminar(Long id) {

        if (consultaRepository.existsById(id)) {

            consultaRepository.deleteById(id);

            return true;

        }

        return false;

    }

}