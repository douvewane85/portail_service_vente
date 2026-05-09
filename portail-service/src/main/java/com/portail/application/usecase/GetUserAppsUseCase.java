package com.portail.application.usecase;

import com.portail.application.dto.AppWithPermissionsResponse;
import com.portail.domain.exception.ResourceNotFoundException;
import com.portail.domain.model.AppWithPermissions;
import com.portail.domain.model.User;
import com.portail.domain.model.UserId;
import com.portail.domain.repository.UserRepository;
import com.portail.domain.service.PermissionDomainService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GetUserAppsUseCase {

    private final UserRepository userRepository;
    private final PermissionDomainService permissionDomainService;

    public GetUserAppsUseCase(UserRepository userRepository, PermissionDomainService permissionDomainService) {
        this.userRepository = userRepository;
        this.permissionDomainService = permissionDomainService;
    }

    public List<AppWithPermissionsResponse> execute(Long userIdValue) {
        UserId userId = new UserId(userIdValue);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userIdValue));

        List<AppWithPermissions> appsWithPerms = permissionDomainService.calculerDroitsEffectifs(user);

        return appsWithPerms.stream()
                .map(awp -> new AppWithPermissionsResponse(
                        awp.application().getApplicationId().value(),
                        awp.application().getAppName().value(),
                        awp.application().getBaseUrl().value(),
                        awp.application().getDescription(),
                        awp.permissions()
                ))
                .collect(Collectors.toList());
    }
}
