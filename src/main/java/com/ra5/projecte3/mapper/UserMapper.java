package com.ra5.projecte3.mapper;

import com.ra5.projecte3.dto.AcademicProfileDTO;
import com.ra5.projecte3.dto.UserRequestDTO;
import com.ra5.projecte3.dto.UserResponseDTO;
import com.ra5.projecte3.model.AcademicProfile;
import com.ra5.projecte3.model.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Component encarregat de convertir entre el document User i els seus DTOs.
 *
 * @Component fa que Spring el gestioni com un bean i el pugui injectar al Service.
 *
 * Regles bàsiques:
 * - El Mapper s'usa des del Service, mai des del Controller.
 * - El Controller sempre treballa amb DTOs.
 * - El Repository sempre treballa amb entitats (User).
 */
@Component
public class UserMapper {

    /**
     * Converteix un document User a UserResponseDTO.
     *
     * @param user el document de MongoDB
     * @return el DTO de resposta, o null si l'entrada és null
     */
    public UserResponseDTO toDto(User user) {
        // Null-safe: si l'usuari és null, retornem null sense llançar excepció
        if (user == null) {
            return null;
        }

        UserResponseDTO dto = new UserResponseDTO();

        // Copiem tots els camps de l'entitat al DTO
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole());
        dto.setDataCreated(user.getDataCreated());

        // Si l'usuari té perfil acadèmic, el convertim a DTO
        // Si no en té (null), el camp del DTO queda null — sense excepció
        if (user.getAcademicProfile() != null) {
            AcademicProfile profile = user.getAcademicProfile();
            AcademicProfileDTO profileDTO = new AcademicProfileDTO(
                    profile.getGrade(),
                    profile.getCourse(),
                    profile.getObservations(),
                    profile.getStatus()
            );
            dto.setAcademicProfile(profileDTO);
        }

        return dto;
    }

    /**
     * Converteix un UserRequestDTO a un document User.
     * No assigna l'id (el genera MongoDB automàticament en fer save()).
     *
     * @param request el DTO rebut del client
     * @return el document User llest per guardar, o null si l'entrada és null
     */
    public User toEntity(UserRequestDTO request) {
        // Null-safe: si el request és null, retornem null
        if (request == null) {
            return null;
        }

        User user = new User();

        // Copiem els camps del DTO a l'entitat
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        // La data de creació l'assigna el servidor, no el client
        user.setDataCreated(LocalDateTime.now());

        // Si el camp grade no és null, creem un AcademicProfile i l'assignem
        // Si grade és null, el camp academicProfile queda null (sense perfil acadèmic)
        if (request.getGrade() != null) {
            AcademicProfile profile = new AcademicProfile();
            profile.setGrade(request.getGrade());
            profile.setCourse(request.getCourse());
            profile.setObservations(request.getObservations());
            // Estat per defecte "ACTIVE" en crear
            profile.setStatus("ACTIVE");
            user.setAcademicProfile(profile);
        }

        return user;
    }
}
