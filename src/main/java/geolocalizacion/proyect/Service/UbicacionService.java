package geolocalizacion.proyect.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import geolocalizacion.proyect.Model.Ubicacion;
import geolocalizacion.proyect.Repository.UbicacionRepository;

@Service
public class UbicacionService {

    private final UbicacionRepository ubicacionRepository;

    public UbicacionService(UbicacionRepository ubicacionRepository) {
        this.ubicacionRepository = ubicacionRepository;
    }

    public Ubicacion registrarUbicacion(Ubicacion ubicacion) {
        if (ubicacion.getFechaHora() == null) {
            ubicacion.setFechaHora(LocalDateTime.now());
        }
        return ubicacionRepository.save(ubicacion);
    }

    public List<Ubicacion> obtenerTodasLasUbicaciones() {
        return ubicacionRepository.findAll();
    }

    public void eliminarUbicacion(Long id) {
        ubicacionRepository.deleteById(id);
    }
}