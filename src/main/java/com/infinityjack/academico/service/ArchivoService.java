package com.infinityjack.academico.service;

import com.infinityjack.academico.entity.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ArchivoService {
    @Value("${app.upload.dir}")
    private String uploadDir;

    public void guardarFoto(Usuario usuario, MultipartFile foto) throws Exception {
        if (foto == null || foto.isEmpty()) {
            return;
        }

        Files.createDirectories(Paths.get(uploadDir));
        String nombreArchivo = UUID.randomUUID() + "_" + foto.getOriginalFilename();
        Path ruta = Paths.get(uploadDir).resolve(nombreArchivo);
        Files.write(ruta, foto.getBytes());

        usuario.setFotoNombre(nombreArchivo);
        usuario.setFotoUrl("/uploads/" + nombreArchivo);
    }

    public void eliminarFoto(Usuario usuario) {
        try {
            if (usuario.getFotoNombre() != null) {
                Files.deleteIfExists(Paths.get(uploadDir).resolve(usuario.getFotoNombre()));
            }
        } catch (Exception e) {
        }
    }
}
