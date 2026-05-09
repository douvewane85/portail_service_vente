package com.portail.domain.service;

import com.portail.domain.model.AppWithPermissions;
import com.portail.domain.model.Application;
import com.portail.domain.model.User;
import com.portail.domain.repository.ApplicationRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PermissionDomainService {

    private final ApplicationRepository applicationRepository;

    public PermissionDomainService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public List<AppWithPermissions> calculerDroitsEffectifs(User user) {
        return user.getAppPermissions().stream()
                .map(permission -> {
                    Optional<Application> appOpt = applicationRepository.findById(permission.applicationId());
                    return appOpt.map(app -> new AppWithPermissions(app, permission.permissions())).orElse(null);
                })
                .filter(appWithPerms -> appWithPerms != null)
                .collect(Collectors.toList());
    }
}
