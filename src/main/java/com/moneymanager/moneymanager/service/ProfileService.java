package com.moneymanager.moneymanager.service;

import com.moneymanager.moneymanager.dto.ProfileDTO;
import com.moneymanager.moneymanager.entity.ProfileEntity;
import com.moneymanager.moneymanager.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final EmaiService emaiService;

    public ProfileDTO registerProfile(ProfileDTO profileDTO){
        ProfileEntity newProfile = toEntity(profileDTO);
        newProfile.setActivationToken(UUID.randomUUID().toString());
        newProfile = profileRepository.save(newProfile);

        //send activation email
        try {
            String activationLink = "http://localhost:8080/api/v1.0/activate?token=" + newProfile.getActivationToken();
            String subject = "Activate your Money Manager account";
            String body = "Hello " + newProfile.getName() + ",\n\n" +
                         "Thank you for registering with Money Manager!\n\n" +
                         "Please click on the link below to activate your account:\n" +
                         activationLink + "\n\n" +
                         "Best regards,\n" +
                         "Money Manager Team";
            emaiService.sendEmail(newProfile.getEmail(), subject, body);
        } catch (Exception e) {
            // Log the error but don't fail the registration
            System.err.println("Failed to send activation email: " + e.getMessage());
            e.printStackTrace();
        }

        return toDto(newProfile);
    }


    //convert profileDTO to entity
    public ProfileEntity toEntity(ProfileDTO profileDTO){
        return ProfileEntity.builder()
                .id(profileDTO.getId())
                .email(profileDTO.getEmail())
                .name(profileDTO.getName())
                .password(profileDTO.getPassword())
                .profileImageUrl(profileDTO.getProfileImageUrl())
                .createAt(profileDTO.getCreateAt())
                .updateAt(profileDTO.getUpdateAt())
                .build();
    }

    //convert  entity to dto
    public ProfileDTO toDto(ProfileEntity profileEntity){
        return ProfileDTO.builder()
                .id(profileEntity.getId())
                .email(profileEntity.getEmail())
                .name(profileEntity.getName())
                .profileImageUrl(profileEntity.getProfileImageUrl())
                .createAt(profileEntity.getCreateAt())
                .updateAt(profileEntity.getUpdateAt())
                .build();
    }

    public Boolean activationToken(String token){
        return profileRepository.findByActivationToken(token).map(profile -> {
            profile.setIsActive(true);
            profileRepository.save(profile);
            return true;
        }).orElse(false);
    }
}
