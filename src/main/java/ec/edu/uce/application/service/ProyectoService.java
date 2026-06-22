package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Proyecto;
import ec.edu.uce.domain.repository.ProyectoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProyectoService {

    @Inject
    private ProyectoRepository proyectoRepository;


    public void crear(Proyecto proyecto) {
        this.proyectoRepository.crear(proyecto);
    }

    public Proyecto encontrarId(Integer id) {
        return this.proyectoRepository.encontrarId(id);
    }
}
